--
-- String Functions
--
SELECT BIRTH_PLACE FROM hc848.MITRE_PATIENT;

-- Question: Consider a scenario where you have a MITRE_PATIENT table with a BIRTH_PLACE
-- column containing values like “City, State, Country Code”. You can use these functions
-- to break down this column into separate parts like city, state, and country code.

SELECT
    -- extracts the city name
    SUBSTR(
        BIRTH_PLACE,
        1,
        INSTR(BIRTH_PLACE, '  ') - 1
    ) AS city,
    -- extracts the state
    SUBSTR(
        BIRTH_PLACE,
        INSTR(BIRTH_PLACE, '  ') + 2,
        INSTR(BIRTH_PLACE, '  ', 1, 2) - INSTR(BIRTH_PLACE, '  ') - 1
    ) AS state,
    -- extracts the country code
    SUBSTR(
        BIRTH_PLACE,
        - 2
    ) AS country_code
FROM hc848.MITRE_PATIENT;

-- Add enclosed characters to make sure additional space are not added in the beginning or end of each extracted column.
SELECT
    '['||SUBSTR(
        BIRTH_PLACE,
        1,
        INSTR(BIRTH_PLACE, '  ') - 1
    ) ||']' AS city,
    '['||SUBSTR(
        BIRTH_PLACE,
        INSTR(BIRTH_PLACE, '  ') + 2,
        INSTR(BIRTH_PLACE, '  ', 1, 2) - INSTR(BIRTH_PLACE, '  ') - 1
    ) ||']' AS state,
    '['||SUBSTR(
        BIRTH_PLACE,
        - 2
    ) ||']' AS country_code
FROM hc848.MITRE_PATIENT;

-- There was an extra SPACE at the end of "STATE" in ther query above
SELECT
    '['||SUBSTR(
        BIRTH_PLACE,
        1,
        INSTR(BIRTH_PLACE, '  ') - 1
    ) ||']' AS city,
    '['||SUBSTR(
        BIRTH_PLACE,
        INSTR(BIRTH_PLACE, '  ') + 2,
        INSTR(BIRTH_PLACE, '  ', 1, 2) - INSTR(BIRTH_PLACE, '  ') - 2
    ) ||']' AS state,
    '['||SUBSTR(
        BIRTH_PLACE,
        - 2
    ) ||']' AS country_code
FROM hc848.MITRE_PATIENT;












--
-- CASE WHEN
--

-- Question 1: Number of male/female patients?

SELECT GENDER, count(*)
  FROM hc848.MITRE_PATIENT
 GROUP BY GENDER
 ORDER BY GENDER;

-- Question 2: Number of male/female patients in each county?

SELECT COUNTY, GENDER, count(*)
  FROM hc848.MITRE_PATIENT
 GROUP BY COUNTY, GENDER
 ORDER BY COUNTY, GENDER;

-- Question 2.B: Number of male/female patients in each county (male/female patients in different columns)?

SELECT m.COUNTY, m.MALE_PATIENTS, f.FEMALE_PATIENTS, m.MALE_PATIENTS + f.FEMALE_PATIENTS TOTAL_PATIENTS
FROM
(
SELECT COUNTY, count(*) MALE_PATIENTS
  FROM hc848.MITRE_PATIENT
 WHERE GENDER = 'M' 
 GROUP BY COUNTY, GENDER
) m
JOIN
(
SELECT COUNTY, count(*) FEMALE_PATIENTS
  FROM hc848.MITRE_PATIENT
 WHERE GENDER = 'F' 
 GROUP BY COUNTY, GENDER
) f
ON m.COUNTY = f.COUNTY
ORDER BY 1;

-- Question 2.C: (CASE WHEN) Number of male/female patients in each county (male/female patients in different columns)?

SELECT COUNTY
     , count( CASE WHEN GENDER = 'M' THEN 1 ELSE NULL END ) MALE_PATIENTS
     , count( CASE WHEN GENDER = 'F' THEN 1 ELSE NULL END ) FEMALE_PATIENTS
     , count(*) TOTAL_PATIENTS
  FROM hc848.MITRE_PATIENT
 GROUP BY COUNTY;

SELECT COUNTY
     , sum( CASE WHEN GENDER = 'M' THEN 1 ELSE 0 END ) MALE_PATIENTS
     , sum( CASE WHEN GENDER = 'F' THEN 1 ELSE 0 END ) FEMALE_PATIENTS
     , count(*) TOTAL_PATIENTS
  FROM hc848.MITRE_PATIENT
 GROUP BY COUNTY;

-- Question 2.D: (CASE WHEN) Number of male/female patients in each county (counties in different columns)?

SELECT GENDER
     , count( CASE WHEN COUNTY = 'Barnstable County' THEN 1 END ) Barnstable
     , count( CASE WHEN COUNTY = 'Berkshire County' THEN 1 END ) Berkshire
     , count( CASE WHEN COUNTY = 'Bristol County' THEN 1 END ) Bristol
     , count( CASE WHEN COUNTY = 'Dukes County' THEN 1 END ) Dukes
     , count( CASE WHEN COUNTY = 'Essex County' THEN 1 END ) Essex
     , count( CASE WHEN COUNTY = 'Franklin County' THEN 1 END ) Franklin
     , count( CASE WHEN COUNTY = 'Hampden County' THEN 1 END ) Hampden
     , count( CASE WHEN COUNTY = 'Hampshire County' THEN 1 END ) Hampshire
     , count( CASE WHEN COUNTY = 'Middlesex County' THEN 1 END ) Middlesex
     , count( CASE WHEN COUNTY = 'Nantucket County' THEN 1 END ) Nantucket
     , count( CASE WHEN COUNTY = 'Norfolk County' THEN 1 END ) Norfolk
     , count( CASE WHEN COUNTY = 'Plymouth County' THEN 1 END ) Plymouth
     , count( CASE WHEN COUNTY = 'Suffolk County' THEN 1 END ) Suffolk
     , count( CASE WHEN COUNTY = 'Worcester County' THEN 1 END ) Worcester
     , count(*) TOTAL_PATIENTS
  FROM hc848.MITRE_PATIENT
 GROUP BY GENDER;


-- Question 2.E: (CASE WHEN) Number of patients by race in each city (cities in different columns)?

SELECT count(DISTINCT city ) FROM hc848.MITRE_PATIENT;
-- 237












--
-- CASE WHEN PRACTICE QUESTIONS (DATA_MELBOURNE_HOUSING Dataset)
--

SELECT * FROM hc848.DATA_MELBOURNE_HOUSING;

DESCRIBE hc848.DATA_MELBOURNE_HOUSING;

 

----------------------------------------------------------------------------------------------------

 


--Q1: Using hc848.DATA_MELBOURNE_HOUSING, display: ADDRESS, PRICE, a new column called PRICE_CATEGORY
--    Rules:
--           -"Cheap" if PRICE < 500000
--           -"Moderate" if PRICE is between 500000 and 999999
--           -"Expensive" if PRICE >= 1000000
--           -Consider addresses only in the Ripponlea Suburb

--Answer:

SELECT
    ADDRESS,
    PRICE,
    CASE
        WHEN PRICE < 500000 THEN 'Cheap'
        WHEN PRICE < 1000000 THEN 'Moderate'
        WHEN PRICE >= 1000000 THEN 'Expensive'
        ELSE 'Unknown'
    END AS PRICE_CATEGORY
FROM hc848.DATA_MELBOURNE_HOUSING
WHERE SUBURB='Ripponlea';

 

----------------------------------------------------------------------------------------------------

 

--Q2: Using hc848.DATA_MELBOURNE_HOUSING, display: ADDRESS, BEDROOM, a column called HOME_SIZE
--    Rules:
--           -"Small" for 0–1 bedrooms
--           -"Medium" for 2–3 bedrooms
--           -"Large" for 4 or more bedrooms
--           -Consider addresses only in the Ripponlea Suburb

--Answer:


SELECT
    ADDRESS,
    BEDROOM,
    CASE
        WHEN BEDROOM <= 1 THEN 'Small'
        WHEN BEDROOM <= 3 THEN 'Medium'
        WHEN BEDROOM >= 4 THEN 'Large'
        ELSE 'Unknown'
    END AS HOME_SIZE
FROM hc848.DATA_MELBOURNE_HOUSING
WHERE SUBURB='Ripponlea';

 

---------------------------------------------------------------------------------------------------

 

--Q3: Using hc848.DATA_MELBOURNE_HOUSING, display: ADDRESS, YEARBUILT, a column called HOUSE_AGE
--    Rules:
--           -"Old" if YEARBUILT < 1990
--           -"Middle Age" if YEARBUILT is between 1990 and 2010
--           -"New" if YEARBUILT > 2010
--           -Consider only 3 bedroom houses with addresses only in the Armadale Suburb
--           -Only consider addresses where YEARBUILT is available

--Answer:


SELECT
    ADDRESS,
    YEARBUILT,
    CASE
        WHEN TO_NUMBER(YEARBUILT) < 1990 THEN 'Old'
        WHEN TO_NUMBER(YEARBUILT) <= 2010 THEN 'Middle Age'
        ELSE 'New'
    END AS HOUSE_AGE
FROM hc848.DATA_MELBOURNE_HOUSING
WHERE BEDROOM=3 and SUBURB='Armadale' and YEARBUILT is not null;

 

----------------------------------------------------------------------------------------------------

 

--Q4: Using hc848.DATA_MELBOURNE_HOUSING, display: ADDRESS, ROOMS, a column called ROOM_LABEL
--    Rules:
--           -"Studio" if rooms = 1
--           -"Family Home" if rooms is between 2 and 4
--           -"Luxury Home" if rooms > 4
--           -Consider addresses only in the Brunswick West Suburb and by sellerg='Jellis'

--Answer:


SELECT
    ADDRESS,
    ROOMS,
    CASE
        WHEN ROOMS = 1 THEN 'Studio'
        WHEN ROOMS BETWEEN 2 AND 4 THEN 'Family Home'
        WHEN ROOMS > 4 THEN 'Luxury Home'
        ELSE 'Unknown'
    END AS ROOM_LABEL
FROM hc848.DATA_MELBOURNE_HOUSING
WHERE SUBURB='Brunswick West' and SELLERG='Jellis';

 

----------------------------------------------------------------------------------------------------

 

--Q5:
--Using the table hc848.DATA_MELBOURNE_HOUSING, write one SQL query that returns:
--      -each REGIONNAME
--      -the total number of houses in that region
--      -the number of “expensive” houses (where PRICE >= 1000000)
--      -the percentage of expensive houses in that region
--Only include regions that contain at least 20 houses with non-null prices.
--Sort the results by the percentage of expensive houses from highest to lowest.

--Instructions:
--1. Solve the problem once using CASE WHEN
--2. Solve the problem once without using CASE WHEN


--Answer:
--Solution Using CASE WHEN:

SELECT
    REGIONNAME,
    COUNT(*) AS TOTAL_HOUSES,
    SUM(
        CASE
            WHEN PRICE >= 1000000 THEN 1
            ELSE 0
        END
    ) AS EXPENSIVE_HOUSES,
    ROUND(
        SUM(
            CASE
                WHEN PRICE >= 1000000 THEN 1
                ELSE 0
            END
        ) * 100.0 / COUNT(*),
        2
    ) AS EXPENSIVE_PERCENT
FROM hc848.DATA_MELBOURNE_HOUSING
WHERE PRICE IS NOT NULL
GROUP BY REGIONNAME
HAVING COUNT(*) >= 20
ORDER BY EXPENSIVE_PERCENT DESC;

--Solution Without CASE WHEN:


SELECT
    t.REGIONNAME,
    t.TOTAL_HOUSES,
    COUNT(e.PRICE) AS EXPENSIVE_HOUSES,
    ROUND(
        COUNT(e.PRICE) * 100.0 / t.TOTAL_HOUSES,
        2
    ) AS EXPENSIVE_PERCENT
FROM
(
    SELECT
        REGIONNAME,
        COUNT(*) AS TOTAL_HOUSES
    FROM hc848.DATA_MELBOURNE_HOUSING
    WHERE PRICE IS NOT NULL
    GROUP BY REGIONNAME
    HAVING COUNT(*) >= 20
) t
LEFT JOIN hc848.DATA_MELBOURNE_HOUSING e
    ON t.REGIONNAME = e.REGIONNAME
   AND e.PRICE >= 1000000
GROUP BY
    t.REGIONNAME,
    t.TOTAL_HOUSES
ORDER BY EXPENSIVE_PERCENT DESC;

