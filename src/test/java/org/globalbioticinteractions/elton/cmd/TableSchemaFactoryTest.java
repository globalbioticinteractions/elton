package org.globalbioticinteractions.elton.cmd;

import org.junit.Test;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;

public class TableSchemaFactoryTest {
    private void assertSchema(String header, String data, String delimiter,
                              String... columnNames) throws IOException {
        TableSchema schema = new TableSchemaFactory().create("file:data.csv", "test",
                Arrays.asList(header, data));
        assertEquals(delimiter, schema.getDelimiter());
        assertEquals(Arrays.asList(columnNames), schema.getColumnNames());
    }

    @Test
    public void semicolonTableWithCommaInHeader() throws IOException {
        assertSchema("species;visits, mean;site", "Example;3;\"north;east\"", ";",
                "species", "visits, mean", "site");
    }

    @Test
    public void tabTableWithCommaInHeader() throws IOException {
        assertSchema("species\tvisits, mean\tsite", "Example\t3\tmeadow", "\t",
                "species", "visits, mean", "site");
    }

    @Test
    public void keepsCommaWhenBothWidthsMatch() throws IOException {
        assertSchema("species,mean;site", "example,3;meadow", ",", "species", "mean;site");
    }

    @Test
    public void keepsCommaWhenNeitherWidthMatches() throws IOException {
        assertSchema("species,mean;site", "incomplete", ",", "species", "mean;site");
    }

    @Test
    public void supportsHeaderOnly() throws IOException {
        assertSchema("species,mean;site", null, ",", "species", "mean;site");
        assertSchema("species;visits", null, ";", "species", "visits");
    }
}
