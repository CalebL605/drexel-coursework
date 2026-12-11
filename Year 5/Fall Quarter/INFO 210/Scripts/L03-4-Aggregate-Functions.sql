--
-- Aggregation Functions
--

-- Regular DB functions
select name, upper(name), lower(name) from hc848.COMPANY;
-- upper, lower, round, trunc, to_char, to_date

 

-- Aggregation Functions: change the result of query regarding the number of resulting rows/records
>> COUNT
>> SUM
>> MIN
>> MAX
>> AVG

SELECT * FROM hc848.MITRE_PATIENT;
-- 1171 records
-- * >> all columns

SELECT first_name, upper(first_name) FROM hc848.MITRE_PATIENT;



--
-- COUNT
--

SELECT count(*) FROM hc848.MITRE_PATIENT;
-- * >> record
-- 1,171

SELECT * FROM hc848.MITRE_PATIENT WHERE GENDER='M';

SELECT count(*) FROM hc848.MITRE_PATIENT WHERE GENDER='M';
-- 562

SELECT count(*) FROM hc848.MITRE_PATIENT WHERE GENDER='F';
-- 609

SELECT * FROM hc848.MITRE_PATIENT WHERE GENDER='W';
-- no rows >> empty table

SELECT count(*) FROM hc848.MITRE_PATIENT WHERE GENDER='W';
-- 0

-- Using aggregation functions will NEVER result empty tables !!!

-- other ways to use COUNT

-- count(*) >> number of records
SELECT count(*) FROM hc848.MITRE_PATIENT;

-- count(column) >> number of records in which that column has a NOT NULL VALUE
SELECT count(SSN) FROM hc848.MITRE_PATIENT;

SELECT count(*), count(SSN) FROM hc848.MITRE_PATIENT;
-- 1171    1171 : from all 1,171 records , all have a valid NOT NULL SSN (no missing values in SSN)

SELECT count(*), count(PASSPORT), count(*)-count(PASSPORT) FROM hc848.MITRE_PATIENT;
-- 1171    898 273

SELECT count(*) FROM hc848.MITRE_PATIENT WHERE PASSPORT IS NULL;
-- 273


SELECT count(*), count(PATIENT_ID), count(*)-count(PATIENT_ID) FROM hc848.MITRE_PATIENT;
-- 1171    1171 0

SELECT count(*) FROM hc848.MITRE_PATIENT WHERE PATIENT_ID IS NULL;
-- 0 

SELECT * FROM hc848.MITRE_PATIENT WHERE PATIENT_ID IS NULL;
-- no rows

SELECT count(*), count(gender) FROM hc848.MITRE_PATIENT;

SELECT DISTINCT GENDER FROM hc848.MITRE_PATIENT;
-- M , F

-- count(DISTINCT column) >> number of distinct values in that column 
SELECT count(*), count(gender), count(DISTINCT gender) FROM hc848.MITRE_PATIENT;
-- 1171 1171 2 (many duplicates)

SELECT count(*), count(passport), count(DISTINCT passport) FROM hc848.MITRE_PATIENT;
-- 1171 898 898 ( no duplicates )

SELECT count(*), count(SSN), count(DISTINCT SSN) FROM hc848.MITRE_PATIENT;
-- 1171    1171 1170 (1 duplicate)

SELECT count(*), count(PATIENT_ID), count(DISTINCT PATIENT_ID) FROM hc848.MITRE_PATIENT;
-- 1171    1171 1171 (full match >> column is unique >> no duplicates)



--
-- MIN / MAX (column) >> numbers / dates
--

SELECT HEALTHCARE_EXPENSES FROM hc848.MITRE_PATIENT;
-- 1,171 rows

SELECT min(HEALTHCARE_EXPENSES),max(HEALTHCARE_EXPENSES) FROM hc848.MITRE_PATIENT;
-- 1822.16    2145924.4
-- min/max DO NOT consider NULL values

SELECT min(BIRTHDATE), max(BIRTHDATE) FROM hc848.MITRE_PATIENT;
-- 22-DEC-09 (Oldest person / Earliest date) 22-MAR-20 (Youngest person / Oldest date)

SELECT to_char ( min(BIRTHDATE) , 'mm/dd/yyyy')
     , to_char( max(BIRTHDATE) , 'mm/dd/yyyy')
FROM hc848.MITRE_PATIENT;
-- 12/22/1909    03/22/2020

SELECT min( to_char ( BIRTHDATE , 'mm/dd/yyyy') )
     , max( to_char( BIRTHDATE , 'mm/dd/yyyy') )
FROM hc848.MITRE_PATIENT;
-- 12/22/1909    03/22/2020 (expected)
-- 01/01/1958    12/29/2016 (returned)
-- Comparing the date string alphabetically

SELECT min( to_char ( BIRTHDATE , 'yyyy/mm/dd') )
     , max( to_char( BIRTHDATE , 'yyyy/mm/dd') )
FROM hc848.MITRE_PATIENT;
-- 1909/12/22    2020/03/22
-- Putting year/month/day order it will give the right answer



--
-- SUM / AVG
--

SELECT HEALTHCARE_EXPENSES, HEALTHCARE_COVERAGE FROM hc848.MITRE_PATIENT;

SELECT min(HEALTHCARE_EXPENSES)
     , max(HEALTHCARE_EXPENSES)
     , sum(HEALTHCARE_EXPENSES)
     , avg(HEALTHCARE_EXPENSES)
     , min(HEALTHCARE_COVERAGE)
     , max(HEALTHCARE_COVERAGE)
     , sum(HEALTHCARE_COVERAGE)
     , avg(HEALTHCARE_COVERAGE)
FROM hc848.MITRE_PATIENT;

SELECT sum(HEALTHCARE_EXPENSES) - sum(HEALTHCARE_COVERAGE)
FROM hc848.MITRE_PATIENT;
-- 880601560.78 (expenses left to be paid after coverage)

-- what is the ratio (%) of coverage paid by insurance companies
SELECT sum(HEALTHCARE_COVERAGE) / sum(HEALTHCARE_EXPENSES)
      , round ( 100*sum(HEALTHCARE_COVERAGE) / sum(HEALTHCARE_EXPENSES) , 2)
FROM hc848.MITRE_PATIENT;
-- 1.69%



--
-- Aggregate Functions
--

-- How do electric vehicles perform in terms of range with full charge?

SELECT * FROM hc848.ELECTRIC_VEHICLES;

SELECT count(*) FROM hc848.ELECTRIC_VEHICLES;
-- 143,596

SELECT min(ELECTRIC_RANGE)            MIN_RANGE
     , max(ELECTRIC_RANGE)            MAX_RANGE
     , round(avg(ELECTRIC_RANGE),2)   AVG_RANGE
     , count(ELECTRIC_RANGE)          NUM_VEHICLES_RANGE_AVAILABLE
     , count(*)-count(ELECTRIC_RANGE) NUM_VEHICLES_MISSING_RANGE
     , sum(ELECTRIC_RANGE)/count(ELECTRIC_RANGE) -- avg function
     , sum(ELECTRIC_RANGE)/count(*)              -- wrong
FROM hc848.ELECTRIC_VEHICLES;

-- how many vehicles per make?

SELECT DISTINCT make FROM hc848.ELECTRIC_VEHICLES; 

SELECT count(*), count(make) FROM hc848.ELECTRIC_VEHICLES; 
-- 143596 143596

SELECT DISTINCT make, count(*) FROM hc848.ELECTRIC_VEHICLES; 
-- ORA-00937: not a single-group group function

SELECT make, count(*) FROM hc848.ELECTRIC_VEHICLES; 
-- ORA-00937: not a single-group group function

--
-- GROUP BY (includes DISTINCT)
--

SELECT <columns> | *
FROM <table>
WHERE <conditions>
GROUP BY <columns>
ORDER BY <columns>
FETCH FIRST...;

SELECT make, count(*) FROM hc848.ELECTRIC_VEHICLES;
  
SELECT make, count(*) 
FROM hc848.ELECTRIC_VEHICLES
GROUP BY make; 

-- how many vehicles per make that we have info about price?

SELECT count(*), count(BASE_MSRP) FROM hc848.ELECTRIC_VEHICLES;

SELECT make, count(*) 
FROM hc848.ELECTRIC_VEHICLES
WHERE BASE_MSRP IS NOT NULL
GROUP BY make; 

SELECT make, count(*), count(BASE_MSRP) 
FROM hc848.ELECTRIC_VEHICLES
-- WHERE BASE_MSRP IS NOT NULL
GROUP BY make; 

-- how many vehicles in each state?
SELECT state, count(*) 
FROM hc848.ELECTRIC_VEHICLES 
GROUP BY state
ORDER BY STATE;
 
SELECT state, count(*) 
FROM hc848.ELECTRIC_VEHICLES 
GROUP BY state
ORDER BY count(*);

-- which state has the highest number of vehicles?
SELECT state, count(*) 
FROM hc848.ELECTRIC_VEHICLES 
GROUP BY state
ORDER BY count(*) DESC
FETCH FIRST ROW ONLY;

-- how many vehicles in each state and city?
SELECT state, city, count(*) 
FROM hc848.ELECTRIC_VEHICLES 
GROUP BY state, city;

-- how many vehicles per make that we have info about price?
SELECT make, count(*) 
FROM hc848.ELECTRIC_VEHICLES
WHERE BASE_MSRP IS NOT NULL
GROUP BY make; 

-- how many vehicles per make that price is between 50000 and 100000 ?
SELECT min(BASE_MSRP),max(BASE_MSRP) FROM hc848.ELECTRIC_VEHICLES;

SELECT count(*) 
FROM hc848.ELECTRIC_VEHICLES
WHERE BASE_MSRP BETWEEN 50000 and 100000; 

-- which cities have more than 1,000 vehicles registered?
SELECT state, city, count(*) 
FROM hc848.ELECTRIC_VEHICLES 
-- WHERE count(*) > 1000 
GROUP BY state, city;



--
-- GROUP BY ... HAVING
--
-- Aggregation cannot be used in the WHERE clause so you use GROUP BY ... HAVING

SELECT <columns> | *
FROM <table>
WHERE <conditions>
GROUP BY <columns>
HAVING <aggregation-conditions>
ORDER BY <columns>
FETCH FIRST...;

SELECT state, city, count(*) 
FROM hc848.ELECTRIC_VEHICLES 
GROUP BY state, city
HAVING count(*) > 1000;

SELECT * FROM hc848.MITRE_PATIENT;

SELECT count(*), sum(HEALTHCARE_EXPENSES) FROM hc848.MITRE_PATIENT;
-- 1,171; 895745796.37

-- how many patients in each gender?
SELECT GENDER, count(*) FROM hc848.MITRE_PATIENT GROUP BY GENDER;
-- M 562
-- F 609

-- how many patients in each gender, total expenses?
SELECT GENDER, count(*), sum(HEALTHCARE_EXPENSES)
FROM hc848.MITRE_PATIENT 
GROUP BY GENDER;
-- M 562 436458228.67
-- F 609 459287567.7



--
-- Homework
--

SELECT PRODUCT_LINE, ROUND(AVG(UNIT_PRICE),1) AS average_price
FROM hc848.data_supermarket_details
GROUP BY PRODUCT_LINE;
 
SELECT CITY
     , SUM(TOTAL) total_revenue
     , COUNT(distinct INVOICE_ID) AS num_trans
FROM hc848.data_supermarket_details
GROUP BY CITY;
 
SELECT CITY
     , CUSTOMER_TYPE
     , MAX(GROSS_INCOME) AS highest_gross_income
FROM hc848.data_supermarket_details
GROUP BY CITY, CUSTOMER_TYPE;
 
SELECT PAYMENT, COUNT(*) AS transaction_count
FROM hc848.data_supermarket_details
WHERE CITY = 'Naypyitaw' AND TOTAL > 500
GROUP BY PAYMENT;
 
SELECT PRODUCT_LINE
     , SUM(QUANTITY) AS total_quant_sold
     , ROUND(AVG(UNIT_PRICE), 2) AS average_price
FROM hc848.data_supermarket_details
WHERE TOTAL > 500
GROUP BY PRODUCT_LINE;
 
SELECT USER, race, count(*) AS missing_passport_num_count
FROM hc848.mitre_patient
WHERE passport IS NULL
GROUP BY race;

SELECT USER, county, count(*) AS female_patients_count
FROM hc848.mitre_patient
WHERE gender = 'F'
GROUP BY county;

SELECT USER
     , gender
     , marital_status
     , sum(healthcare_expenses) AS total_healthcare_expenses
FROM hc848.mitre_patient
WHERE deathdate IS NULL
GROUP BY gender, marital_status
ORDER BY gender, marital_status;

SELECT USER
     , gender
     , sum(healthcare_expenses) AS total_healthcare_expenses
     , sum(healthcare_coverage) AS total_healthcare_coverage
     , sum(healthcare_expenses) - sum(healthcare_coverage) AS uncovered_total_healthcare_expenses
FROM hc848.mitre_patient
GROUP BY gender;

SELECT USER
     , county
     , round(100 * sum(healthcare_coverage) / sum(healthcare_expenses), 2) AS coverage_percentage
FROM hc848.mitre_patient
GROUP BY county
ORDER BY coverage_percentage DESC
FETCH FIRST ROW ONLY;