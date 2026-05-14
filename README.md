
# Reward Calculation API

## Overview
Spring Boot REST API to calculate customer reward points based on transactions.

## Reward Logic
- 2 points for every $1 spent over $100  
- 1 point for every $1 spent between $50–$100  

## APIs to Test

### 1. Get rewards for a customer
http://localhost:8090/api/rewards/1

### 2. Get all transactions
http://localhost:8090/api/rewards/getAllTransaction
