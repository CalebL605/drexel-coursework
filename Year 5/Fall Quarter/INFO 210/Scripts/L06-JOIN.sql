--
-- SQL Joins
--

SELECT <columns>
FROM <tables>
WHERE ... 
GROUP BY...
HAVING ...
ORDER BY...;

SELECT count(*) FROM hc848.MITRE_PATIENT;
-- 1171

SELECT count(*) FROM hc848.MITRE_PATIENT_ALLERGY;
-- 597

SELECT * FROM hc848.MITRE_PATIENT_ALLERGY;

-- how many patients in each gender?
SELECT gender, count(*), count(DISTINCT PATIENT_ID) 
FROM hc848.MITRE_PATIENT
GROUP BY gender;

-- how many patients per allergy?
SELECT allergy_code, allergy_description, count(*), count(PATIENT_ID), count(DISTINCT PATIENT_ID)
FROM   hc848.MITRE_PATIENT_ALLERGY
GROUP BY allergy_code, allergy_description;

-- how many allergies reported in each gender?
SELECT * FROM hc848.MITRE_PATIENT;
SELECT * FROM hc848.MITRE_PATIENT_ALLERGY;

SELECT * FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY;

SELECT count(*) FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY;
-- 1171 ?
-- 597 ?
-- 1171 + 597 ?
-- 699,087 = 1171 * 597

SELECT PATIENT_ID, PATIENT_ID FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY;
-- column ambiguously defined (same column in both table)

SELECT MITRE_PATIENT.PATIENT_ID, MITRE_PATIENT_ALLERGY.PATIENT_ID 
  FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY;

SELECT MITRE_PATIENT.PATIENT_ID, MITRE_PATIENT_ALLERGY.PATIENT_ID 
  FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY
 WHERE MITRE_PATIENT.PATIENT_ID = MITRE_PATIENT_ALLERGY.PATIENT_ID;

SELECT count(*)
  FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY
 WHERE MITRE_PATIENT.PATIENT_ID = MITRE_PATIENT_ALLERGY.PATIENT_ID;
-- 597
-- WHY 597? 

-- how many patients in each gender?
SELECT MITRE_PATIENT.GENDER, count(*), count(MITRE_PATIENT.PATIENT_ID), count(DISTINCT MITRE_PATIENT.PATIENT_ID)
     , count(MITRE_PATIENT_ALLERGY.PATIENT_ID), count(DISTINCT MITRE_PATIENT_ALLERGY.PATIENT_ID)
  FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY
 WHERE MITRE_PATIENT.PATIENT_ID = MITRE_PATIENT_ALLERGY.PATIENT_ID
 GROUP BY MITRE_PATIENT.GENDER;

SELECT MITRE_PATIENT.GENDER, count(*), count(DISTINCT MITRE_PATIENT_ALLERGY.PATIENT_ID)
  FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY
 WHERE MITRE_PATIENT.PATIENT_ID = MITRE_PATIENT_ALLERGY.PATIENT_ID
 GROUP BY MITRE_PATIENT.GENDER;

-- M(male)     252 63
-- F(female) 345 78
-- count(*) >> number of allergy records
-- count(DISTINCT PATIENT_ID) >> number of patients
-- 63 male patients have 252 allergy records

SELECT a.GENDER, count(*), count(DISTINCT b.PATIENT_ID)
  FROM hc848.MITRE_PATIENT a, hc848.MITRE_PATIENT_ALLERGY b
 WHERE a.PATIENT_ID = b.PATIENT_ID
 GROUP BY a.GENDER;

--
-- JOIN (two or more tables in the same query, linked to each other
--

SELECT a.GENDER, count(*), count(DISTINCT b.PATIENT_ID)
  FROM hc848.MITRE_PATIENT a, hc848.MITRE_PATIENT_ALLERGY b, c, d, e, f
 WHERE a.PATIENT_ID = b.PATIENT_ID -- JOIN conditions
   AND a.? = c.?
   AND b.? = d.?
   AND d.? = e.?
   AND c.? = f.?
   AND MARITAL_STATUS = 'M' -- FILTER conditions
   AND RACE = '?' 
 GROUP BY a.GENDER;

-- (1) FROM + WHERE
SELECT a.GENDER, count(*), count(DISTINCT b.PATIENT_ID)
  FROM hc848.MITRE_PATIENT a, hc848.MITRE_PATIENT_ALLERGY b
 WHERE a.PATIENT_ID = b.PATIENT_ID
 GROUP BY a.GENDER;

/*
SELECT ...
FROM <table a> JOIN <table b> ON a.<column> = b.<column>
                JOIN <table c> ON <join-condition>
                JOIN <table d> ON <join-condition>
WHERE <filter-conditions>
...
*/

-- (2) FROM + JOIN + ON
SELECT a.GENDER, count(*), count(DISTINCT b.PATIENT_ID)
  FROM hc848.MITRE_PATIENT a JOIN hc848.MITRE_PATIENT_ALLERGY b ON a.PATIENT_ID = b.PATIENT_ID
 GROUP BY a.GENDER;

SELECT a.GENDER, count(*), count(DISTINCT b.PATIENT_ID)
  FROM hc848.MITRE_PATIENT a JOIN hc848.MITRE_PATIENT_ALLERGY b ON a.PATIENT_ID = b.PATIENT_ID
 WHERE MARITAL_STATUS = 'M'
 GROUP BY a.GENDER;

--
-- Types of JOINs
--

-- how many patients per allergy?
SELECT allergy_code, allergy_description, count(DISTINCT PATIENT_ID)
FROM   hc848.MITRE_PATIENT_ALLERGY
GROUP BY allergy_code, allergy_description;
-- total number of patients: NOT 597, NOT 1171

-- how many different allergies per patients?
SELECT PATIENT_ID, count(DISTINCT allergy_code)
FROM   hc848.MITRE_PATIENT_ALLERGY 
GROUP BY PATIENT_ID;
-- 141 patients with 597 allergies

SELECT b.PATIENT_ID, b.First_Name, b.Last_Name, b.BirthDate, count(DISTINCT a.allergy_code) number_allergies
  FROM hc848.MITRE_PATIENT_ALLERGY a 
  JOIN hc848.MITRE_PATIENT b ON a.PATIENT_ID = b.PATIENT_ID
 GROUP BY b.PATIENT_ID,b.First_Name, b.Last_Name, b.BirthDate
 ORDER BY b.Last_Name, b.First_Name
;

-- what about the other patients?
-- 141 patients out of 1171

SELECT MITRE_PATIENT.PATIENT_ID, MITRE_PATIENT_ALLERGY.PATIENT_ID FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY;

SELECT count(distinct MITRE_PATIENT.PATIENT_ID), count(distinct MITRE_PATIENT_ALLERGY.PATIENT_ID) 
  FROM hc848.MITRE_PATIENT, hc848.MITRE_PATIENT_ALLERGY;
-- 1171 141

-- what about the other patients?

--(a)
SELECT b.PATIENT_ID, b.First_Name, b.Last_Name, b.BirthDate, count(DISTINCT a.allergy_code) number_allergies
  FROM hc848.MITRE_PATIENT_ALLERGY a RIGHT JOIN hc848.MITRE_PATIENT b ON a.PATIENT_ID = b.PATIENT_ID
 GROUP BY b.PATIENT_ID,b.First_Name, b.Last_Name, b.BirthDate
 ORDER BY b.Last_Name, b.First_Name
;
-- 1171

--(b)
SELECT b.PATIENT_ID, b.First_Name, b.Last_Name, b.BirthDate, count(DISTINCT a.allergy_code) number_allergies
  FROM hc848.MITRE_PATIENT_ALLERGY a LEFT JOIN hc848.MITRE_PATIENT b ON a.PATIENT_ID = b.PATIENT_ID
 GROUP BY b.PATIENT_ID,b.First_Name, b.Last_Name, b.BirthDate
 ORDER BY b.Last_Name, b.First_Name
;
-- still 141 patients: no allergy NOT matching with a patient

--(c same as a)
SELECT b.PATIENT_ID, b.First_Name, b.Last_Name, b.BirthDate, count(DISTINCT a.allergy_code) number_allergies
  FROM hc848.MITRE_PATIENT b LEFT JOIN hc848.MITRE_PATIENT_ALLERGY a ON a.PATIENT_ID = b.PATIENT_ID
 GROUP BY b.PATIENT_ID,b.First_Name, b.Last_Name, b.BirthDate
 ORDER BY b.Last_Name, b.First_Name
;
-- 1171

SELECT b.PATIENT_ID, b.First_Name, b.Last_Name, b.BirthDate
      , count(DISTINCT a.allergy_code) number_allergies
      , count(*)            -- incorrect
      , count(b.PATIENT_ID) -- incorrect
  FROM hc848.MITRE_PATIENT b LEFT JOIN hc848.MITRE_PATIENT_ALLERGY a ON a.PATIENT_ID = b.PATIENT_ID
 GROUP BY b.PATIENT_ID,b.First_Name, b.Last_Name, b.BirthDate
 ORDER BY b.Last_Name, b.First_Name
;

-- What is the total BASE_COST of procedures in each County?

SELECT a.COUNTY, sum(b.BASE_COST)
FROM hc848.MITRE_PATIENT a JOIN hc848.MITRE_PATIENT_PROCEDURE b ON a.PATIENT_ID = b.PATIENT_ID
GROUP BY a.COUNTY
ORDER BY a.COUNTY;

-- What is the total BASE_COST of procedures in each County for each Gender?

SELECT a.GENDER, a.COUNTY, sum(b.BASE_COST)
FROM hc848.MITRE_PATIENT a JOIN hc848.MITRE_PATIENT_PROCEDURE b ON a.PATIENT_ID = b.PATIENT_ID
GROUP BY a.COUNTY, a.GENDER
ORDER BY a.GENDER, a.COUNTY;

SELECT * FROM hc848.MITRE_PATIENT;
SELECT * FROM hc848.MITRE_PATIENT_IMMUNIZATION;

SELECT p.COUNTY
    , count(*) AS immunizations_count_in_2015
FROM hc848.MITRE_PATIENT p
JOIN hc848.MITRE_PATIENT_IMMUNIZATION i
  ON p.PATIENT_ID = i.PATIENT_ID
WHERE to_char(i.IMMUNIZATION_DATE, 'YYYY') = '2015'
GROUP BY p.COUNTY
ORDER BY count(*) DESC;

SELECT i.IMMUNIZATION_DESCRIPTION
     , sum(i.BASE_COST) AS total_cost
     , count(DISTINCT i.PATIENT_ID) AS patient_count
FROM hc848.MITRE_PATIENT p
JOIN hc848.MITRE_PATIENT_IMMUNIZATION i
  ON p.PATIENT_ID = i.PATIENT_ID
WHERE p.COUNTY = 'Middlesex County' 
  AND to_char(i.IMMUNIZATION_DATE, 'YYYY') = '2015'
GROUP BY i.IMMUNIZATION_DESCRIPTION
ORDER BY upper(i.IMMUNIZATION_DESCRIPTION);