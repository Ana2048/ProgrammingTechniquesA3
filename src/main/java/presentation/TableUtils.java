package presentation; // sau utils dacă vrei să o separi

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

public class TableUtils {

    /**
     * Setează datele într-un JTable folosind reflexie, dinamic pentru orice tip de obiect.
     *
     * @param table JTable-ul de completat
     * @param list  Lista de obiecte de același tip
     * @param <T>   Tipul generic
     */
    public static <T> void setTableFromList(JTable table, List<T> list) {
        if (list == null || list.isEmpty()) return;

        Class<?> clazz = list.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();

        String[] columnNames = Arrays.stream(fields)
                .map(Field::getName)
                .toArray(String[]::new);

        Object[][] data = new Object[list.size()][fields.length];

        for (int i = 0; i < list.size(); i++) {
            T obj = list.get(i);
            for (int j = 0; j < fields.length; j++) {
                fields[j].setAccessible(true);
                try {
                    data[i][j] = fields[j].get(obj);
                } catch (IllegalAccessException e) {
                    data[i][j] = "ERROR";
                }
            }
        }

        table.setModel(new DefaultTableModel(data, columnNames));
    }
}
