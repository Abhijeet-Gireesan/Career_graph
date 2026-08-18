package org.example;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Session;
import org.neo4j.driver.Values;

public class Main {

    // =========================================================
    // DATABASE CONFIGURATION
    // =========================================================

    private static final String URI =
            "bolt+s://db-d4f26991.databases.cognodb.com";

    private static final String USERNAME = "cognodb";

    // Put your working password here for now
    private static final String PASSWORD =
            System.getenv("COGNODB_PASSWORD");


    public static void main(String[] args) {

        try (Driver driver = GraphDatabase.driver(
                URI,
                AuthTokens.basic(USERNAME, PASSWORD))) {

            // =================================================
            // TEST CONNECTION
            // =================================================

            driver.verifyConnectivity();

            System.out.println();
            System.out.println("======================================");
            System.out.println(" Connected to CognoDB successfully!");
            System.out.println("======================================");


            try (Session session = driver.session()) {

                // =================================================
                // 1. CREATE / SEED THE CAREER GRAPH
                // =================================================

                seedDatabase(session);

                // =================================================
                // 2. DISPLAY GRAPH SUMMARY
                // =================================================

                showGraphSummary(session);

                // =================================================
                // 3. RECOMMEND JOBS FOR ABHIJEET
                // =================================================

                recommendJobs(session, "Abhijeet");

                // =================================================
                // 4. FIND MISSING SKILLS
                // =================================================

                findMissingSkills(
                        session,
                        "Abhijeet",
                        "Full Stack Developer"
                );

                // =================================================
                // 5. MULTI-HOP GRAPH TRAVERSAL
                // =================================================

                multiHopCareerPath(session, "Abhijeet");
            }

        } catch (Exception e) {

            System.out.println();
            System.out.println("======================================");
            System.out.println(" Database operation failed!");
            System.out.println("======================================");

            e.printStackTrace();
        }
    }


    // =========================================================
    // SEED DATABASE
    // =========================================================

    private static void seedDatabase(Session session) {

        System.out.println();
        System.out.println("Creating Career Graph...");
        System.out.println("--------------------------------------");


        String query = """

                // =================================================
                // SKILLS
                // =================================================

                MERGE (java:Skill {name: $java})

                MERGE (python:Skill {name: $python})

                MERGE (sql:Skill {name: $sql})

                MERGE (react:Skill {name: $react})

                MERGE (spring:Skill {name: $spring})

                MERGE (javascript:Skill {name: $javascript})

                MERGE (mongodb:Skill {name: $mongodb})

                MERGE (docker:Skill {name: $docker})


                // =================================================
                // RELATED SKILLS
                // =================================================

                MERGE (java)-[:RELATED_TO]->(spring)

                MERGE (java)-[:RELATED_TO]->(javascript)

                MERGE (javascript)-[:RELATED_TO]->(react)

                MERGE (python)-[:RELATED_TO]->(sql)

                MERGE (java)-[:RELATED_TO]->(sql)

                MERGE (spring)-[:RELATED_TO]->(docker)


                // =================================================
                // COMPANIES
                // =================================================

                MERGE (tcs:Company {
                    name: $tcs
                })

                MERGE (infosys:Company {
                    name: $infosys
                })

                MERGE (wipro:Company {
                    name: $wipro
                })


                // =================================================
                // JOBS
                // =================================================

                MERGE (backend:Job {
                    title: $backendTitle
                })

                MERGE (fullstack:Job {
                    title: $fullstackTitle
                })

                MERGE (pythonDev:Job {
                    title: $pythonTitle
                })

                MERGE (softwareEngineer:Job {
                    title: $softwareTitle
                })


                // =================================================
                // BACKEND DEVELOPER REQUIREMENTS
                // =================================================

                MERGE (backend)-[:REQUIRES]->(java)

                MERGE (backend)-[:REQUIRES]->(spring)

                MERGE (backend)-[:REQUIRES]->(sql)

                MERGE (backend)-[:REQUIRES]->(docker)


                // =================================================
                // FULL STACK DEVELOPER REQUIREMENTS
                // =================================================

                MERGE (fullstack)-[:REQUIRES]->(java)

                MERGE (fullstack)-[:REQUIRES]->(javascript)

                MERGE (fullstack)-[:REQUIRES]->(react)

                MERGE (fullstack)-[:REQUIRES]->(sql)

                MERGE (fullstack)-[:REQUIRES]->(mongodb)


                // =================================================
                // PYTHON DEVELOPER REQUIREMENTS
                // =================================================

                MERGE (pythonDev)-[:REQUIRES]->(python)

                MERGE (pythonDev)-[:REQUIRES]->(sql)

                MERGE (pythonDev)-[:REQUIRES]->(mongodb)

                MERGE (pythonDev)-[:REQUIRES]->(docker)


                // =================================================
                // SOFTWARE ENGINEER REQUIREMENTS
                // =================================================

                MERGE (softwareEngineer)-[:REQUIRES]->(java)

                MERGE (softwareEngineer)-[:REQUIRES]->(python)

                MERGE (softwareEngineer)-[:REQUIRES]->(sql)

                MERGE (softwareEngineer)-[:REQUIRES]->(docker)


                // =================================================
                // JOB -> COMPANY
                // =================================================

                MERGE (backend)-[:OFFERED_BY]->(tcs)

                MERGE (fullstack)-[:OFFERED_BY]->(infosys)

                MERGE (pythonDev)-[:OFFERED_BY]->(wipro)

                MERGE (softwareEngineer)-[:OFFERED_BY]->(tcs)


                // =================================================
                // PERSON
                // =================================================

                MERGE (person:Person {
                    name: $person
                })


                // =================================================
                // PERSON -> SKILLS
                // =================================================

                MERGE (person)-[:HAS_SKILL]->(java)

                MERGE (person)-[:HAS_SKILL]->(sql)

                MERGE (person)-[:HAS_SKILL]->(javascript)

                MERGE (person)-[:HAS_SKILL]->(react)


                RETURN
                    count(DISTINCT person) AS people,
                    count(DISTINCT java) +
                    count(DISTINCT python) +
                    count(DISTINCT sql) +
                    count(DISTINCT react) +
                    count(DISTINCT spring) +
                    count(DISTINCT javascript) +
                    count(DISTINCT mongodb) +
                    count(DISTINCT docker) AS skills,

                    count(DISTINCT backend) +
                    count(DISTINCT fullstack) +
                    count(DISTINCT pythonDev) +
                    count(DISTINCT softwareEngineer) AS jobs,

                    count(DISTINCT tcs) +
                    count(DISTINCT infosys) +
                    count(DISTINCT wipro) AS companies
                """;


        var result = session.run(
                query,
                Values.parameters(

                        // Skills
                        "java", "Java",
                        "python", "Python",
                        "sql", "SQL",
                        "react", "React",
                        "spring", "Spring Boot",
                        "javascript", "JavaScript",
                        "mongodb", "MongoDB",
                        "docker", "Docker",

                        // Companies
                        "tcs", "TCS",
                        "infosys", "Infosys",
                        "wipro", "Wipro",

                        // Jobs
                        "backendTitle", "Backend Developer",
                        "fullstackTitle", "Full Stack Developer",
                        "pythonTitle", "Python Developer",
                        "softwareTitle", "Software Engineer",

                        // Person
                        "person", "Abhijeet"
                )
        );


        var record = result.single();


        System.out.println(
                "People: " +
                        record.get("people").asInt()
        );

        System.out.println(
                "Skills: " +
                        record.get("skills").asInt()
        );

        System.out.println(
                "Jobs: " +
                        record.get("jobs").asInt()
        );

        System.out.println(
                "Companies: " +
                        record.get("companies").asInt()
        );

        System.out.println("--------------------------------------");
        System.out.println("Career Graph seeded successfully!");
    }


    // =========================================================
    // GRAPH SUMMARY
    // =========================================================

    private static void showGraphSummary(Session session) {

        System.out.println();
        System.out.println("GRAPH SUMMARY");
        System.out.println("--------------------------------------");


        String query = """

                MATCH (n)

                RETURN labels(n)[0] AS type,
                       count(n) AS total

                ORDER BY type
                """;


        var result = session.run(query);


        while (result.hasNext()) {

            var record = result.next();

            System.out.println(
                    record.get("type").asString()
                            + ": "
                            + record.get("total").asInt()
            );
        }
    }


    // =========================================================
    // JOB RECOMMENDATION
    // =========================================================

    private static void recommendJobs(
            Session session,
            String personName) {

        System.out.println();
        System.out.println("JOB RECOMMENDATIONS FOR " +
                personName.toUpperCase());

        System.out.println("--------------------------------------");


        String query = """

                MATCH (p:Person {name: $person})
                      -[:HAS_SKILL]->
                      (s:Skill)
                      <-[:REQUIRES]-
                      (j:Job)
                      -[:OFFERED_BY]->
                      (c:Company)

                WITH j,
                     c,
                     count(DISTINCT s) AS matchedSkills

                MATCH (j)-[:REQUIRES]->(requiredSkill:Skill)

                WITH j,
                     c,
                     matchedSkills,
                     count(DISTINCT requiredSkill) AS totalSkills

                RETURN
                    j.title AS job,
                    c.name AS company,
                    matchedSkills,
                    totalSkills

                ORDER BY matchedSkills DESC
                """;


        var result = session.run(
                query,
                Values.parameters(
                        "person", personName
                )
        );


        while (result.hasNext()) {

            var record = result.next();

            int matched =
                    record.get("matchedSkills").asInt();

            int total =
                    record.get("totalSkills").asInt();

            double percentage =
                    ((double) matched / total) * 100;


            System.out.printf(
                    "%s | %s | %d/%d skills | %.0f%%%n",
                    record.get("job").asString(),
                    record.get("company").asString(),
                    matched,
                    total,
                    percentage
            );
        }
    }


    // =========================================================
    // MISSING SKILLS
    // =========================================================

    private static void findMissingSkills(
            Session session,
            String personName,
            String jobTitle) {

        System.out.println();
        System.out.println(
                "MISSING SKILLS FOR: " + jobTitle
        );

        System.out.println("--------------------------------------");


        String query = """

                MATCH (j:Job {title: $job})
                      -[:REQUIRES]->
                      (s:Skill)

                OPTIONAL MATCH
                    (p:Person {name: $person})
                    -[:HAS_SKILL]->
                    (s)

                WHERE p IS NULL

                RETURN s.name AS missingSkill

                ORDER BY missingSkill
                """;


        var result = session.run(
                query,
                Values.parameters(
                        "person", personName,
                        "job", jobTitle
                )
        );


        boolean found = false;


        while (result.hasNext()) {

            found = true;

            var record = result.next();

            System.out.println(
                    "Missing: " +
                            record.get("missingSkill").asString()
            );
        }


        if (!found) {

            System.out.println(
                    "You already have all required skills!"
            );
        }
    }


    // =========================================================
    // MULTI-HOP CAREER PATH
    // =========================================================

    private static void multiHopCareerPath(
            Session session,
            String personName) {

        System.out.println();
        System.out.println(
                "MULTI-HOP CAREER PATHS"
        );

        System.out.println("--------------------------------------");


        String query = """

                MATCH
                    (p:Person {name: $person})
                    -[:HAS_SKILL]->
                    (current:Skill)
                    -[:RELATED_TO]->
                    (related:Skill)
                    <-[:REQUIRES]-
                    (j:Job)
                    -[:OFFERED_BY]->
                    (c:Company)

                RETURN DISTINCT
                    current.name AS currentSkill,
                    related.name AS relatedSkill,
                    j.title AS job,
                    c.name AS company

                ORDER BY currentSkill, job
                """;


        var result = session.run(
                query,
                Values.parameters(
                        "person", personName
                )
        );


        while (result.hasNext()) {

            var record = result.next();


            System.out.println(
                    record.get("currentSkill").asString()
                            + " → "
                            + record.get("relatedSkill").asString()
                            + " → "
                            + record.get("job").asString()
                            + " → "
                            + record.get("company").asString()
            );
        }
    }
}