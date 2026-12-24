package org.globalbioticinteractions.elton.cmd;

import java.io.IOException;
import java.util.List;

import static org.globalbioticinteractions.elton.cmd.TableSchemaUtil.inferColumnNames;
import static org.globalbioticinteractions.elton.cmd.CmdInit.inferColumnNamesTSV;

public class TableSchemaFactory {
    public TableSchema create(String urlString, String citation, List<String> firstTwoLines) throws IOException {

        TableSchema tableSchema = new TableSchema();
        tableSchema.setUrlString(urlString);
        tableSchema.setCitation(citation);
        tableSchema.setFirstTwoLines(firstTwoLines);

        // Prefer a delimiter that explains the first record as well as the header.
        // If the record is missing or inconclusive, preserve header-only inference.
        for (boolean matchDataRow : new boolean[]{true, false}) {
            String delimiter = ",";
            List<String> columnNames = inferColumnNames(firstTwoLines, null, matchDataRow);
            if (columnNames.isEmpty()) {
                delimiter = "\t";
                columnNames = inferColumnNamesTSV(firstTwoLines);
            }
            if (columnNames.isEmpty()) {
                delimiter = ";";
                columnNames = inferColumnNames(firstTwoLines, ';', matchDataRow);
            }
            tableSchema.setDelimiter(delimiter);
            tableSchema.setColumnNames(columnNames);
            if (!columnNames.isEmpty()) {
                break;
            }
        }
        return tableSchema;
    }
}
