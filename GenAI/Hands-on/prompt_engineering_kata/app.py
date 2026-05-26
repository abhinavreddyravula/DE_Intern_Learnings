# app.py

import streamlit as st
import json


# Stage 1: Question Refinement

def refine_question(user_input):
    user_input_lower = user_input.lower()

    if "amazon" in user_input_lower and "sales" in user_input_lower:
        return {
            "company": "Amazon",
            "refined_question": "What is the total sales revenue of Amazon for 2023?",
            "database": "sales_db"
        }

    elif "google" in user_input_lower and "profit" in user_input_lower:
        return {
            "company": "Google",
            "refined_question": "What is the total profit of Google for the latest financial year?",
            "database": "finance_db"
        }

    elif "apple" in user_input_lower:
        return {
            "company": "Apple",
            "refined_question": "What is the total revenue of Apple for 2022?",
            "database": "sales_db"
        }

    else:
        return {
            "company": "Unknown",
            "refined_question": user_input,
            "database": "default_db"
        }



# Stage 2: SQL Generation

def generate_sql(refined_data):
    company = refined_data["company"]
    question = refined_data["refined_question"]

    if "sales" in question.lower() or "revenue" in question.lower():
        return f"SELECT revenue FROM sales WHERE company_name = '{company}' AND year = 2023;"

    elif "profit" in question.lower():
        return f"SELECT profit FROM finance WHERE company_name = '{company}' ORDER BY year DESC LIMIT 1;"

    else:
        return "SELECT * FROM table;"


# Streamlit UI

st.set_page_config(page_title="LLM SQL Pipeline Demo", layout="centered")

st.title(" Two-Stage LLM System")
st.write("This demo shows **Prompt Chaining** using rule-based logic.")

# Input
user_input = st.text_input("Enter your question:")

if st.button("Run Pipeline"):

    if user_input.strip() == "":
        st.warning("Please enter a question.")
    else:
        # Stage 1
        refined = refine_question(user_input)

        st.subheader("🔹 Stage 1: Refined Output (JSON)")
        st.json(refined)

        # Stage 2
        sql_query = generate_sql(refined)

        st.subheader("🔹 Stage 2: Generated SQL Query")
        st.code(sql_query, language="sql")

        # Explanation
        st.subheader("📌 Pipeline Flow")
        st.markdown("""
        **User Input → Refinement → JSON → SQL Generation → Final Query**
        """)