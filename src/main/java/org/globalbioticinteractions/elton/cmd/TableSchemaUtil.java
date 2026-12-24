package org.globalbioticinteractions.elton.cmd;

import com.Ostermiller.util.LabeledCSVParser;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.eol.globi.util.CSVTSVUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TableSchemaUtil {
    public static List<String> inferColumnNames(List<String> firstTwoLines) throws IOException {
        return inferColumnNames(firstTwoLines, null);
    }

    static List<String> inferColumnNames(List<String> firstTwoLines, Character delimiter) throws IOException {
        return inferColumnNames(firstTwoLines, delimiter, false);
    }

    static List<String> inferColumnNames(List<String> firstTwoLines, Character delimiter,
                                         boolean matchDataRow) throws IOException {
        try (InputStream inputStream = IOUtils.toInputStream(
                StringUtils.join(firstTwoLines, "\n"), StandardCharsets.UTF_8)) {
            return inferColumnNames(inputStream, delimiter, matchDataRow);
        }
    }

    static List<String> inferColumnNames(InputStream inputStream, Character delimiter) throws IOException {
        return inferColumnNames(inputStream, delimiter, false);
    }

    private static List<String> inferColumnNames(InputStream inputStream, Character delimiter,
                                                 boolean matchDataRow) throws IOException {
        try {
            LabeledCSVParser csvParser = new LabeledCSVParser(CSVTSVUtil.createCSVParser(inputStream));
            if (delimiter != null) {
                csvParser.changeDelimiter(delimiter);
            }
            String[] labels = csvParser.getLabels();
            if (labels != null && labels.length > 1) {
                if (matchDataRow) {
                    String[] values = csvParser.getLine();
                    if (values == null || values.length != labels.length) {
                        return Collections.emptyList();
                    }
                }
                return new ArrayList<>(Arrays.asList(labels));
            }
        } catch (IOException ex) {
            return Collections.emptyList();
        }
        return Collections.emptyList();
    }
}
