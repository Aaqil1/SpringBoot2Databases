package com.aaqil.springboot2databases.demo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

@Service
public class DbSelectionService {

    private final JdbcTemplate primaryJdbc;
    private final JdbcTemplate secondaryJdbc;

    public DbSelectionService(
            @Qualifier("primaryDataSource") DataSource primary,
            @Qualifier("secondaryDataSource") DataSource secondary
    ) {
        this.primaryJdbc = new JdbcTemplate(primary);
        this.secondaryJdbc = new JdbcTemplate(secondary);
    }

    public String ping(TargetDb db) {
        var jdbc = switch (db) {
            case PRIMARY -> primaryJdbc;
            case SECONDARY -> secondaryJdbc;
        };

        // Same query on both DBs; just proves we can select the target DB at runtime.
        return jdbc.queryForObject("select 'ok'", String.class);
    }
}
