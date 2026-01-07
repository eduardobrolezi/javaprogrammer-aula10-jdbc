package br.com.impacta.aula.javaprogrammer;

import java.sql.*;

public class TesteHSQLDB {
    public static void main(String[] args) {
        try {
            // Carrega o driver
            Class.forName("org.hsqldb.jdbc.JDBCDriver");

            // Conecta ao banco (ajusta o caminho se precisar)
            Connection con = DriverManager.getConnection(
                    "jdbc:hsqldb:file:C:/hsqldb/novobanco;shutdown=true", "SA", "");

            //  Declara o Statement ANTES de usar
            Statement st = con.createStatement();

            // Usa normalmente
            st.execute("CREATE TABLE IF NOT EXISTS pessoas (id INT IDENTITY, nome VARCHAR(50));");
            st.execute("INSERT INTO pessoas (nome) VALUES ('Eduardo');");

            ResultSet rs = st.executeQuery("SELECT * FROM pessoas;");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nome"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
