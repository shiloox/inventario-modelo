package com.evaluacion.platform.u202019498.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import static io.github.encryptorcode.pluralize.Pluralize.pluralize;


public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {
    @Override
    public Identifier toPhysicalCatalogName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }

    @Override
    public Identifier toPhysicalSchemaName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }

    @Override
    public Identifier toPhysicalTableName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(this.toPlural(identifier));
    }

    @Override
    public Identifier toPhysicalSequenceName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }

    /**
     * Convert the given {@link Identifier} text to snake_case.
     *
     * <p>Examples:
     * <ul>
     *   <li>{@code someField -> some_field}</li>
     *   <li>{@code HTTPServer -> http_server}</li>
     * </ul>
     * If {@code identifier} is {@code null} this method returns {@code null}.
     *</p>
     *
     * @param identifier identifier to convert; may be {@code null}
     * @return new {@link Identifier} with snake_cased text, or {@code null}
     */
    private Identifier toSnakeCase(final Identifier identifier) {
        if (identifier == null) return null;
        final String regex = "([a-z])([A-Z])";
        final String replacement = "$1_$2";
        final String newName = identifier.getText()
                .replaceAll(regex, replacement)
                .toLowerCase();
        return Identifier.toIdentifier(newName);
    }

    /**
     * Pluralize the identifier's text using the configured pluralize utility.
     *
     * <p>This method expects a non-null {@code identifier}. If a caller may pass
     * {@code null}, it should guard accordingly before calling.</p>
     *
     * @param identifier identifier to pluralize; expected to be non-null
     * @return new {@link Identifier} with pluralized text
     * @throws NullPointerException if {@code identifier} is {@code null}
     */
    private Identifier toPlural(final Identifier identifier) {
        final String newName = pluralize(identifier.getText());
        return Identifier.toIdentifier(newName);
    }
}
