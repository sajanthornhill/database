package com.premierleague.database.dao.impl;

import org.springframework.jdbc.core.JdbcTemplate;

import com.premierleague.database.dao.PlayerDao;

public class PlayerDaoImpl implements PlayerDao{

    private final JdbcTemplate jdbcTemplate;

    public PlayerDaoImpl(final JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

}
