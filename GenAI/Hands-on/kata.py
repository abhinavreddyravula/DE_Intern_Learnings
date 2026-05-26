import streamlit as st
import requests
import json
import re
from datetime import datetime
import trafilatura

# CONFIG

LLM_API_URL = "http://localhost:1234/v1/chat/completions"
MODEL_NAME = "local-model"


# EXTRACT ARTICLE
def extract_article(url):
    try:
        downloaded = trafilatura.fetch_url(url)
        if not downloaded:
            return None
        return trafilatura.extract(downloaded)
    except:
        return None


# CLEAN LLM OUTPUT

def clean_json(text):
    try:
        # remove ```json or ```
        text = text.replace("```json", "").replace("```", "").strip()

        # extract JSON using regex (MOST IMPORTANT FIX)
        match = re.search(r"\{.*\}", text, re.DOTALL)
        if match:
            return match.group()

        return text
    except:
        return text


# CALL LLM 

def call_llm(prompt):
    try:
        headers = {"Content-Type": "application/json"}

        payload = {
            "model": MODEL_NAME,
            "messages": [
                {"role": "system", "content": "Return ONLY valid JSON. No markdown, no explanation."},
                {"role": "user", "content": prompt}
            ],
            "temperature": 0.2
        }

        response = requests.post(LLM_API_URL, headers=headers, json=payload)
        result = response.json()

        if "choices" not in result:
            return json.dumps({"error": result})

        return result["choices"][0]["message"]["content"]

    except Exception as e:
        return json.dumps({"error": str(e)})


# SUMMARY GENERATION

def generate_summary(article_text):
    today = datetime.today().strftime("%d %B %Y")

    prompt = f"""
Convert the following article into STRICT JSON:

Rules:
- No markdown
- No explanation
- No backticks
- Only JSON

Format:
{{
  "date": "{today}",
  "summary": "4-5 line summary",
  "articleType": "technology / sports / finance / politics / world"
}}

Article:
{article_text}
"""

    return call_llm(prompt)


# Q&A FUNCTION

def ask_question(json_data, question):
    prompt = f"""
Based on this JSON:
{json.dumps(json_data, indent=2)}

Answer: {question}
"""
    return call_llm(prompt)


# STREAMLIT UI
st.title("LLM-Based News Summarization Tool")

if "history" not in st.session_state:
    st.session_state.history = []

url = st.text_input("Enter News Article URL")

if st.button("Generate Summary"):

    if not url:
        st.error("Enter URL first")

    else:
        article = extract_article(url)

        if not article:
            st.error("Could not extract article")
        else:
            raw_output = generate_summary(article)

            # CLEAN OUTPUT (MAIN FIX)
            cleaned = clean_json(raw_output)

            try:
                json_result = json.loads(cleaned)

                st.success("Summary Generated")
                st.json(json_result)

                st.session_state.history.append(json_result)

            except:
                st.error("Still invalid JSON even after cleaning")
                st.code(raw_output)


st.header("Ask Questions")

if st.session_state.history:
    selected = st.selectbox("Select Article", st.session_state.history)
    question = st.text_input("Ask question")

    if st.button("Ask"):
        answer = ask_question(selected, question)
        st.write(answer)

else:
    st.info("No articles generated yet")