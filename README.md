# IDDE laborfeladatok
post
{
"id":1,
"title": "Team Meeting",
"location": "Conference Room A",
"time": "2027-01-01T12:00",
"isOnline": false,
"maxParticipants": 20
}


put
{
"id":20,
"title": "Team Meeng",
"location": "Conference Room A",
"time": "2029-01-01T12:00",
"isOnline": false,
"maxParticipants": 20
}

gradle deploy
/Users/nandorszocs/apache-tomcat-10.1.30/bin/catalina.sh run 

./gradlew :snim2308-desktop:run 


./gradlew bootRun

DROP TABLE events
CREATE TABLE events (
id BIGINT IDENTITY(1,1) PRIMARY KEY,
title NVARCHAR(255) NOT NULL,
location NVARCHAR(255),
time DATETIME2 NOT NULL,
online BIT NOT NULL,
max_participants INT
);

CREATE TABLE events (
id BIGINT IDENTITY(1,1) PRIMARY KEY,
title NVARCHAR(255) NOT NULL,
location NVARCHAR(255),
time DATETIME2 NOT NULL,
online BIT NOT NULL,
maxParticipants INT,
user_id BIGINT,
CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);
SELECT * FROM events

-- Új oszlop hozzáadása (példa)
ALTER TABLE events ADD eventType NVARCHAR(50);

-- Oszlop módosítása (pl. maxParticipants nagyobb értékekhez)
ALTER TABLE events ALTER COLUMN maxParticipants BIGINT;

-- Oszlop átnevezése (pl. location -> eventLocation)
EXEC sp_rename 'events.location', 'eventLocation', 'COLUMN';

-- Egy oszlop törlése (pl. online)
ALTER TABLE events DROP COLUMN online;

-- Egyedi kulcs hozzáadása (pl. title oszlopra)
ALTER TABLE events ADD CONSTRAINT unique_title UNIQUE (title);

-- Adatok lekérdezése
SELECT * FROM events;



{
"title": "Team Meeting",
"location": "Conference Room A",
"time": "2027-01-01T14:00",
"online": false,
"maxParticipants": 202,
"user": {
"id": 1,
"name": "John Doe",
"email": "john.doe@example.com"
}
}

{
"title": "Team Meeting",
"location": "Conference Room A",
"time": "2027-01-01T14:00",
"online": false,
"maxParticipants": 202
}

http://localhost:8080/users/1/events
{
"title": "Team Meeting",
"location": "nerrreerkerrejerjl Room A",
"time": "2027-01-01T14:00",
"online": false,
"maxParticipants": 202,
"user": {
"id": 1,
"name": "John Doe",
"email": "john.doe@example.com"
}
}

{
"name": "John jfk",
"email": "johnf.doe@example.com"
}
