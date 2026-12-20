# Part C — DVWA Penetration Testing (SQL Injection — High Security)

> **Reminder:** Complete all tasks inside your **local DVWA lab only**.

## 1. Execution Log (Stages 1–8)
Record every query used in order with a one-line explanation of what each revealed.

### Stage 1 — Access Mapping
- ...

### Stage 2 — Confirm Injectability
- ...

### Stage 3 — Determine Column Count
- ...

### Stage 4 — Identify the Back End
- ...

### Stage 5 — Enumerate the Schema
- ...

### Stage 6 — Blind Boolean Extraction
- ...

### Stage 7 — Full Extraction (UNION-based)
- ...

### Stage 8 — Offline Cracking
- ...

## 2. Username & Password Hash Dump
| Username | Password Hash | Cracked Plaintext |
| --- | --- | --- |
| | | |

## 3. Answers to Questions
1. **Why does High security change where your input is sent, and why does that matter for how you attack it?**
   - ...
2. **What is the difference between the comment styles `--` and `#` in SQL? Which one worked here, and why?**
   - ...
3. **What does `information_schema` give you access to, and why is it useful during injection?**
   - ...
4. **Why is UNION-based injection only possible once you know the exact column count?**
   - ...
5. **Why did you need a blind technique at all in Stage 6, if UNION-based extraction was eventually possible in Stage 7?**
   - ...
6. **What hashing algorithm does DVWA use for passwords, and what makes it weak?**
   - ...
