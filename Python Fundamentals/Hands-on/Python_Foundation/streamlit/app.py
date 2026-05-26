import streamlit as st
import pandas as pd
import sqlite3

st.title("Daily Expense Tracker")
st.write("Track your daily expenses using Streamlit")

conn = sqlite3.connect("expenses.db", check_same_thread=False)
cursor = conn.cursor()

cursor.execute("""
CREATE TABLE IF NOT EXISTS expenses (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    expense TEXT,
    amount INTEGER,
    category TEXT
)
""")
conn.commit()

st.sidebar.header("Add Expense")
expense_name = st.sidebar.text_input("Expense Name")
amount = st.sidebar.number_input("Amount", min_value=0)
category = st.sidebar.selectbox(
    "Category",
    ["Food", "Travel", "Shopping", "Bills", "Other"]
)

if st.sidebar.button("Add Expense"):
    cursor.execute(
        "INSERT INTO expenses (expense, amount, category) VALUES (?, ?, ?)",
        (expense_name, amount, category)
    )
    conn.commit()
    st.sidebar.success("Expense added to database")


df = pd.read_sql(
    "SELECT expense AS Expense, amount AS Amount, category AS Category FROM expenses",
    conn
)

if not df.empty:
    st.subheader("Expense List")
    st.dataframe(df)

    st.subheader("Total Expense")
    st.write(df["Amount"].sum())

    st.subheader("Category-wise Summary")
    st.write(df.groupby("Category")["Amount"].sum())
