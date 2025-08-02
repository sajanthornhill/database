package com.premierleague.database.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;

import com.premierleague.database.dao.TeamDao;

public class TeamDaoImpl implements TeamDao{
    
    private final JdbcTemplate jdbcTemplate;

    public TeamDaoImpl(final JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    
}
