DROP TABLE IF EXISTS player;
DROP TABLE IF EXISTS team;

-- Create the team table
CREATE TABLE team (
    team_id SERIAL PRIMARY KEY,
    team_name VARCHAR(100) NOT NULL,
    league VARCHAR(100),
    country VARCHAR(100),
    founded_year INT
);

-- Create the player table
CREATE TABLE player (
    player_id SERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    position VARCHAR(50),
    nationality VARCHAR(100),
    date_of_birth DATE,
    team_id INT,
    FOREIGN KEY (team_id) REFERENCES team(team_id)
);