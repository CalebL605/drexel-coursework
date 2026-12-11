--
-- Subqueries
--
-- Review
SELECT * FROM hc848.MITRE_PATIENT;
-- cols = all (N cols)
-- rows = 1171 (now)
SELECT patient_id, first_name, birthdate
  FROM hc848.MITRE_PATIENT
 WHERE marital_status='M';
-- cols = 3
-- rows = 638 (now)
SELECT count(*) FROM hc848.MITRE_PATIENT; -- NO GROUP BY
-- count(*) = 1,171
-- cols = 1
-- rows = 1
SELECT patient_id, first_name, birthdate
  FROM hc848.MITRE_PATIENT
 WHERE marital_status='Z';
-- rows = 0
SELECT count(*)
  FROM hc848.MITRE_PATIENT
 WHERE marital_status='Z';
-- rows = 1
-- ================================= --
-- Main idea:
-- ================================= --
-- TABLE >>> SELECT >>> TABLE
-- ================================= --
-- Example:
-- MITRE_PATIENT >>> SELECT >>> subset of MITRE_PATIENT (some columns, some rows)
-- MITRE_PATIENT >>> SELECT [some] aggr_functions() (no GROUP BY) >>> subset of MITRE_PATIENT (1 row only)
-- MITRE_PATIENT >>> SELECT [one] aggr_function() (no GROUP BY) >>> subset of MITRE_PATIENT (1 column only, 1 row only) >>> SINGLE VALUE
-- ================================= --
SELECT <columns> | *
  FROM <table> | <table> JOIN <table> ON <join-condition> ...
  
SELECT <columns> | *
  FROM <table> 
SELECT <columns> 
  FROM (<query>) 
-- QUERY = SELECT 
SELECT <columns> FROM <table>;
  
SELECT <columns> 
  FROM ( SELECT <columns> FROM <table> );
  
-- INCORRECT
SELECT <columns> 
  FROM SELECT <columns> FROM <table>;
-- FROM SELECT >>> FROM a table named "SELECT"
-- JOIN
SELECT <columns> 
  FROM <table> JOIN <table> ON ...
SELECT <columns> 
  FROM ( SELECT <columns> FROM <table> ) JOIN <table> ON ...
SELECT <columns> 
  FROM <table> JOIN ( SELECT <columns> FROM <table> ) ON ...
SELECT <columns> 
  FROM ( SELECT <columns> FROM <table> ) JOIN ( SELECT <columns> FROM <table> ) ON ...
  
-- multi-level
SELECT <columns> 
  FROM ( SELECT <columns> FROM ( SELECT <columns> FROM ( SELECT <columns> FROM ( SELECT <columns> FROM <table> ) ) ) );
  
--
-- EXAMPLES
--
SELECT * FROM hc848.MITRE_PATIENT;
-- EQUIVALENT
SELECT * FROM ( SELECT * FROM hc848.MITRE_PATIENT );
SELECT PATIENT_ID, FIRST_NAME
  FROM ( SELECT * FROM ( SELECT * FROM hc848.MITRE_PATIENT ) )
 WHERE MARITAL_STATUS = 'M';
-- EQUIVALENT
SELECT PATIENT_ID, FIRST_NAME FROM hc848.MITRE_PATIENT WHERE MARITAL_STATUS = 'M';
---------------------------------
SELECT * FROM hc848.MITRE_PATIENT WHERE GENDER='F';
-- 609 rows
SELECT count(*) FROM hc848.MITRE_PATIENT WHERE GENDER='F';
-- 1 row (result count(*) = 609)
-- EQUIVALENT
SELECT count(*) FROM  ( SELECT * FROM hc848.MITRE_PATIENT WHERE GENDER='F' );
-- 1 row (result count(*) = 609)
SELECT count(*) FROM hc848.MITRE_PATIENT;
-- 1 row >>> 1,171
-- 1 col >>> count(*)
SELECT * FROM ( SELECT count(*) TOT_NUM_PATIENTS FROM hc848.MITRE_PATIENT ) WHERE GENDER='F';
-- ORA-00904: "GENDER": invalid identifier
---------------------------------
SELECT count(DISTINCT passport) FROM hc848.MITRE_PATIENT WHERE GENDER='F';
-- 1 row >> 466
SELECT DISTINCT passport FROM hc848.MITRE_PATIENT WHERE GENDER='F';
-- 467 rows
SELECT count(*), count(DISTINCT passport), count(passport) 
FROM (
   SELECT DISTINCT passport FROM hc848.MITRE_PATIENT WHERE GENDER='F'
);
-- 467 466 466
---------------------------------
SELECT DISTINCT PATIENT_ID, GENDER, DEATHDATE FROM hc848.MITRE_PATIENT;
SELECT count(*)
FROM ( SELECT DISTINCT PATIENT_ID, GENDER, DEATHDATE FROM hc848.MITRE_PATIENT );
-- 1 row >>> 1,171
SELECT count(*)
FROM ( SELECT DISTINCT PATIENT_ID, GENDER, DEATHDATE FROM hc848.MITRE_PATIENT )
WHERE GENDER='F' AND DEATHDATE IS NULL;
-- 1 row >>> 540
SELECT count(*)
FROM ( SELECT DISTINCT PATIENT_ID, GENDER, DEATHDATE FROM hc848.MITRE_PATIENT WHERE GENDER='F' AND DEATHDATE IS NULL );
-- 1 row >>> 540
---------------------------------
SELECT PATIENT_ID, GENDER, DEATHDATE FROM hc848.MITRE_PATIENT WHERE MARITAL_STATUS = 'S';
-- 3 cols
-- 153 rows
SELECT count(*)
FROM ( SELECT PATIENT_ID, GENDER, DEATHDATE FROM hc848.MITRE_PATIENT WHERE MARITAL_STATUS = 'S' );
-- 1 row >>> 153
SELECT count(*)
FROM ( SELECT PATIENT_ID, GENDER, DEATHDATE FROM hc848.MITRE_PATIENT )
WHERE MARITAL_STATUS = 'S';
-- ORA-00904: "MARITAL_STATUS": invalid identifier
SELECT count(*)
FROM ( SELECT PATIENT_ID, GENDER, DEATHDATE, MARITAL_STATUS FROM hc848.MITRE_PATIENT )
WHERE MARITAL_STATUS = 'S';
-- 1 row >>> 153
---------------------------------
SELECT Patient_ID, First_name, 1 -- SINGLE FIXED VALUE 
  FROM hc848.MITRE_PATIENT
 WHERE GENDER = 'F';
 
-- SINGLE VALUE >>> (query) >>> SELECT aggr_func() -- NO GROUP BY
SELECT Patient_ID, First_name, 1, ( select count(*) from hc848.MITRE_PATIENT )
  FROM hc848.MITRE_PATIENT
 WHERE GENDER = 'F';
-- 609 rows
---------------------------------
-- number of patients in each gender?
SELECT GENDER, count(*) 
FROM hc848.MITRE_PATIENT 
GROUP BY GENDER;
/*
M 562
F 609
*/

-- % distribution of patients in each gender?
SELECT GENDER, count(*), count(*) / 1171
FROM hc848.MITRE_PATIENT 
GROUP BY GENDER;

SELECT GENDER, count(*), count(*) / ( SELECT count(*) FROM hc848.MITRE_PATIENT )
FROM hc848.MITRE_PATIENT 
GROUP BY GENDER;

SELECT GENDER, count(*), round ( 100 * count(*) / ( SELECT count(*) FROM hc848.MITRE_PATIENT ) , 2) PERC_DIST_PATIENTS
FROM hc848.MITRE_PATIENT 
GROUP BY GENDER;

-- % distribution of patients in each race?
SELECT RACE, count(*), round ( 100 * count(*) / ( SELECT count(*) FROM hc848.MITRE_PATIENT ) , 2) PERC_DIST_PATIENTS
FROM hc848.MITRE_PATIENT 
GROUP BY RACE;

-- % distribution of female patients in each race?
SELECT RACE, count(*), round ( 100 * count(*) / ( SELECT count(*) FROM hc848.MITRE_PATIENT WHERE GENDER = 'F' ) , 2) PERC_DIST_PATIENTS
FROM hc848.MITRE_PATIENT 
WHERE GENDER = 'F'
GROUP BY RACE;






--
-- Other uses for subqueies
--
-- number of patients in each race?
SELECT RACE
     , count(*)
     , RANK() over (ORDER BY count(*) desc)
  FROM hc848.MITRE_PATIENT 
 GROUP BY RACE;
 
-- what are to top-3 races in number of patients?
SELECT RACE
     , count(*)
  FROM hc848.MITRE_PATIENT 
 GROUP BY RACE
 ORDER BY count(*) desc
 FETCH FIRST 3 ROWS ONLY;
-- 3 first rows
SELECT RACE
     , count(*)
     , RANK() over (ORDER BY count(*) desc)
  FROM hc848.MITRE_PATIENT 
-- WHERE RANK() over (ORDER BY count(*) desc) <= 3 -- INCORRECT
 GROUP BY RACE;
-- window  functions are not allowed here
SELECT * FROM (
    SELECT RACE
         , count(*)
         , DENSE_RANK() over (ORDER BY count(*) desc) RANK_RACE
      FROM hc848.MITRE_PATIENT 
     GROUP BY RACE
)
WHERE RANK_RACE <= 3;
-- top-3 races (3 or more rows, if two or more races have the same number of patients)

--
-- WHERE IN / NOT IN
--
SELECT *
  FROM T
 WHERE T.x IN (SELECT c FROM S);
-- how many patients with allergy?
SELECT count(distinct p.PATIENT_ID), count(*), count(p.PATIENT_ID)
  FROM hc848.MITRE_PATIENT p 
  JOIN hc848.MITRE_PATIENT_ALLERGY a ON p.PATIENT_ID = a.PATIENT_ID
;
SELECT count(distinct a.PATIENT_ID)
FROM hc848.MITRE_PATIENT_ALLERGY a 
;
-- how many patients without allergy?
-- ALL PATIENTS - PATIENTS WITH ALLERGY
SELECT ( select count(*) FROM hc848.MITRE_PATIENT ) - count(distinct a.PATIENT_ID)
FROM hc848.MITRE_PATIENT_ALLERGY a ;
-- ORA-00937: not a single-group group function
-- patients with allergy?
select count(*) FROM hc848.MITRE_PATIENT p
 WHERE p.PATIENT_ID IN ( SELECT DISTINCT a.PATIENT_ID FROM hc848.MITRE_PATIENT_ALLERGY a );
-- 141
-- patients without allergy?
select count(*) FROM hc848.MITRE_PATIENT p
 WHERE p.PATIENT_ID NOT IN ( SELECT DISTINCT a.PATIENT_ID FROM hc848.MITRE_PATIENT_ALLERGY a );
-- 1030
SELECT ( select count(*) FROM hc848.MITRE_PATIENT ) - count(distinct a.PATIENT_ID)
FROM hc848.MITRE_PATIENT_ALLERGY a;
-- ORA-00937: not a single-group group function
SELECT max( ( select count(*) FROM hc848.MITRE_PATIENT ) ) - count(distinct a.PATIENT_ID)
FROM hc848.MITRE_PATIENT_ALLERGY a;
-- max ( ? ) 
-- 1030
--
-- WHERE EXISTS / NOT EXISTS
--
SELECT *
  FROM T
 WHERE T.x IN (SELECT c FROM S);
SELECT *
  FROM T
 WHERE EXISTS (SELECT c FROM S WHERE S.y = T.x);
 
 
 
 
 --
 -- L07 Example - JOIN vs SUBQUERY
 --
select * from hc848.mitre_patient;
select * from hc848.mitre_patient_procedure;

-- Question: Using the tables hc848.mitre_patient and hc848.mitre_patient_procedure, write two SQL queries to return:
-- PATIENT_ID, FIRST_NAME, LAST_NAME, TOTAL_PROCEDURE_COST (the sum of BASE_COST for each patient)
-- Only include patients whose total procedure cost is greater than 1100000.
-- Order the results by decreasing TOTAL_PROCEDURE_COST

-- Solution 1: Using joins only
SELECT a.PATIENT_ID, a.FIRST_NAME, a.LAST_NAME, sum(b.BASE_COST) as TOTAL_PROCEDURE_COST
FROM hc848.mitre_patient a JOIN hc848.mitre_patient_procedure b ON a.PATIENT_ID=b.PATIENT_ID
GROUP BY a.PATIENT_ID, a.FIRST_NAME, a.LAST_NAME
HAVING sum(b.BASE_COST) > 1100000
ORDER BY sum(b.BASE_COST) desc;

-- Solution 2: Using subqueries only
SELECT PATIENT_ID, FIRST_NAME, LAST_NAME, 
      (
          SELECT sum(BASE_COST)
          FROM hc848.mitre_patient_procedure b
          WHERE b.PATIENT_ID=a.PATIENT_ID
      ) as TOTAL_PROCEDURE_COST
FROM hc848.mitre_patient a
WHERE (
          SELECT sum(BASE_COST)
          FROM hc848.mitre_patient_procedure b
          WHERE b.PATIENT_ID=a.PATIENT_ID
      ) > 1100000
ORDER By total_procedure_cost desc;

SELECT count(*), count(DISTINCT t.trip_id) 
FROM hc848.scooter_trip t;

SELECT count(*), count(DISTINCT t.trip_id) 
FROM hc848.scooter_trip t 
JOIN hc848.SCOOTER_PARKING_REPORT p  
  ON p.trip_id = t.trip_id;

SELECT count(*), count(DISTINCT t.trip_id) 
FROM hc848.scooter_trip t 
JOIN hc848.SCOOTER_PARKING_REPORT p  
  ON p.trip_id = t.trip_id 
JOIN hc848.SCOOTER_INCIDENT_REPORT i 
  ON i.trip_id = t.trip_id; 
  
SELECT count(*), count(DISTINCT t.trip_id) 
FROM hc848.scooter_trip t 
JOIN hc848.SCOOTER_PARKING_REPORT p  
  ON p.trip_id = t.trip_id 
JOIN hc848.SCOOTER_INCIDENT_REPORT i 
  ON i.trip_id = t.trip_id
JOIN hc848.SCOOTER_BATTERY_EVENT b 
  ON b.trip_id = t.trip_id;; 