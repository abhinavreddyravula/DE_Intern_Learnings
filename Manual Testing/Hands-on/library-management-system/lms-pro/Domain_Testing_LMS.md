# Domain-Based Testing - Library Management System

## Overview

This document applies Domain-Based Testing concepts using Equivalence Partitioning (EP) and Boundary Value Analysis (BVA) for the Library Management System.

---

## Module 1: Add Book

Requirement:

* Book Name should not be empty
* Author should not be empty

### Equivalence Partitions

EP1 (Valid)

* Book Name contains valid text
* Author contains valid text

Example:

* Book Name = DBMS
* Author = Korth

EP2 (Invalid)

* Book Name empty

EP3 (Invalid)

* Author empty

### Test Cases

| TC ID | Input       | Expected Result         |
| ----- | ----------- | ----------------------- |
| TC01  | DBMS, Korth | Book added successfully |
| TC02  | "", Korth   | Validation message      |
| TC03  | DBMS, ""    | Validation message      |

---

## Module 2: Search Book

Requirement:

* User can search books

### Equivalence Partitions

EP1

* Existing book name

EP2

* Non-existing book name

### Test Cases

| TC ID | Input  | Expected Result       |
| ----- | ------ | --------------------- |
| TC04  | DBMS   | Display matching book |
| TC05  | Python | No results            |

---

## Module 3: Dashboard Count

Requirement:

* Dashboard count updates correctly

### Boundary Value Analysis

| Type | Value |
| ---- | ----- |
| OFF  | -1    |
| ON   | 0     |
| IN   | 1     |
| OUT  | 100   |

### Test Cases

| TC ID | Input          | Expected Result  |
| ----- | -------------- | ---------------- |
| TC06  | 0 books        | Count displays 0 |
| TC07  | 1 book         | Count displays 1 |
| TC08  | Multiple books | Correct count    |

---

## Module 4: Data Persistence

Requirement:

* Data remains after refresh

### Equivalence Partitions

EP1

* Data exists

EP2

* No data exists

### Test Cases

| TC ID | Input                      | Expected Result       |
| ----- | -------------------------- | --------------------- |
| TC09  | Refresh after adding books | Data remains          |
| TC10  | Refresh empty system       | Empty table displayed |

---

## Module 5: Book Name Length Validation

Assumption:

* Maximum book name length = 50

### Boundary Values

| Point | Value |
| ----- | ----- |
| OFF   | 51    |
| ON    | 50    |
| IN    | 49    |
| OUT   | 100   |

### Test Cases

| TC ID | Input         | Expected Result |
| ----- | ------------- | --------------- |
| TC11  | 49 characters | Accept          |
| TC12  | 50 characters | Accept          |
| TC13  | 51 characters | Reject          |

---

## Summary

Add Book → Equivalence Partitioning

Search → Equivalence Partitioning

Dashboard → Boundary Value Analysis

Persistence → Equivalence Partitioning

Length Validation → Boundary Value Analysis
