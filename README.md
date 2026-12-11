
# Apache NiFi – Joke Data Ingestion Pipeline

An end to end ETL project showcasing API ingestion, JSON transformation, routing and PostgreSQL using Apache NiFi and Docker

## Architecture

![NiFi Pipeline](screenshots/Nifi-Flow.png)

## Database Results

![Database Results](screenshots/DBeaver.png)

## Database Design:

Database: jokes

Table: misc_jokes

| Column     | Data type    | Description               |
|------------|--------------|---------------------------|
| id         | SERIAL       | Primary key               |
| joke       | TEXT         | Normalised joke text      |
| category   | VARCHAR(100) | Joke category             |
| joke_type  | VARCHAR(50)  | Single or two-part        |
| created_at | TIMESTAMP    | Record creation timestamp |

## JokeAPI example:

```
{
    "error": false,
    "category": "Misc",
    "type": "twopart",
    "setup": "I WRITE MY JOKES IN CAPITALS.",
    "delivery": "THIS ONE WAS WRITTEN IN PARIS.",
    "flags": {
        "nsfw": false,
        "religious": false,
        "political": false,
        "racist": false,
        "sexist": false,
        "explicit": false
    },
    "id": 77,
    "safe": true,
    "lang": "en"
}
```

# TLDR

This is a NiFi ETL pipeline that consumes jokes from JokeAPI, normalises those that have setup and delivery into one field, then insert into another docker Container.