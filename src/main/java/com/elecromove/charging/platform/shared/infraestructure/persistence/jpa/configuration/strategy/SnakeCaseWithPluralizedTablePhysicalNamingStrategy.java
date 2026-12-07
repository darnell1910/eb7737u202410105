package com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import java.util.Locale;

public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy extends PhysicalNamingStrategyStandardImpl {


    @Override
    public Identifier toPhysicalTableName(Identifier logicalName, JdbcEnvironment context) {
        if (logicalName == null) {
            return null;
        }
        return Identifier.toIdentifier(toPlural(toSnakeCase(logicalName.getText())), logicalName.isQuoted());
    }


    @Override
    public Identifier toPhysicalColumnName(Identifier logicalName, JdbcEnvironment context) {
        if (logicalName == null) {
            return null;
        }
        return Identifier.toIdentifier(toSnakeCase(logicalName.getText()), logicalName.isQuoted());
    }


    private String toSnakeCase(String name) {
        return name
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .replaceAll("([A-Z])([A-Z][a-z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
    }


    private String toPlural(String name) {
        if (name.matches(".*[^aeiou]y$")) {
            return name.substring(0, name.length() - 1) + "ies";
        }
        if (name.matches(".*(s|x|z|ch|sh)$")) {
            return name + "es";
        }
        return name + "s";
    }
}