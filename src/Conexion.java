import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class Conexion {

    Connection con;

    //-------------------------------------------------------------------------------
    public int conectar(String servidor, String base, String usuario, String clave) {
        try {
            String url = "jdbc:mysql://" + servidor + ":3306/" + base;
            Class.forName("com.mysql.jdbc.Driver").newInstance();
            con = DriverManager.getConnection(url, usuario, clave);
            return 1;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }
    //-------------------------------------------------------------------------------

    public int desconectar() {
        try {
            con.close();
            return 1;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }

    //--------------------------------------------------------------------------
    //-------- Muestra el resultado de una consulta en una JTable
    //--------------------------------------------------------------------------
    public int entablar(String consulta, JTable malla) {

        int correcta = 0;

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(consulta);
            ResultSetMetaData rsm = rs.getMetaData();
            DefaultTableModel modelo = (DefaultTableModel) malla.getModel();
            modelo.setColumnCount(0);
            modelo.setRowCount(0);

            for (int k = 1; k <= rsm.getColumnCount(); k++) {
                modelo.addColumn(rsm.getColumnName(k).toUpperCase());
            }

            int renglon = 0;
            while (rs.next()) {
                modelo.insertRow(renglon, new Object[rsm.getColumnCount()]);
                for (int k = 1; k <= rsm.getColumnCount(); k++) {
                    if (rsm.getColumnType(k) == -4) { // tipo blob de imagen
                        byte[] imgBytes = rs.getBytes(k);
                        if (imgBytes != null && imgBytes.length > 0) {
                            int w = malla.getColumnModel().getColumn(k - 1).getWidth();
                            int h = malla.getRowHeight();
                            malla.getColumnModel().getColumn(k - 1).setCellRenderer(new ImageRenderer(w, h));
                            modelo.setValueAt(new ImageIcon(imgBytes), renglon, k - 1);
                        } else {
                            modelo.setValueAt(null, renglon, k - 1);
                        }
                    } else {
                        modelo.setValueAt(rs.getString(k), renglon, k - 1);
                    }
                }
                renglon++;
            }
            correcta = 1;

        } catch (SQLException ex) {
            correcta = 0;
            System.out.println(ex.getMessage());
        }

        return correcta;
    }

    //--------------------------------------------------------------------------
    //-------- Muestra el resultado de una consulta en una JTable
    //--------------------------------------------------------------------------
    public int entablar(String consulta, JTable malla, double... porcentajes) {

        int correcta = 0;

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(consulta);
            ResultSetMetaData rsm = rs.getMetaData();
            DefaultTableModel modelo = (DefaultTableModel) malla.getModel();
            modelo.setColumnCount(0);
            modelo.setRowCount(0);

            for (int k = 1; k <= rsm.getColumnCount(); k++) {
                modelo.addColumn(rsm.getColumnName(k).toUpperCase());
            }

            int renglon = 0;
            while (rs.next()) {
                modelo.insertRow(renglon, new Object[rsm.getColumnCount()]);
                for (int k = 1; k <= rsm.getColumnCount(); k++) {
                    if (rsm.getColumnType(k) == -4) { // tipo blob de imagen
                        byte[] imgBytes = rs.getBytes(k);
                        if (imgBytes != null && imgBytes.length > 0) {
                            int w = malla.getColumnModel().getColumn(k - 1).getWidth();
                            int h = malla.getRowHeight();
                            malla.getColumnModel().getColumn(k - 1).setCellRenderer(new ImageRenderer(w, h));
                            modelo.setValueAt(new ImageIcon(imgBytes), renglon, k - 1);
                        } else {
                            modelo.setValueAt(null, renglon, k - 1);
                        }
                    } else {
                        modelo.setValueAt(rs.getString(k), renglon, k - 1);
                    }
                }
                renglon++;
            }

            if (porcentajes != null && porcentajes.length > 0) {
                setAnchoColumnas(malla, porcentajes);
            }
            correcta = 1;

        } catch (SQLException ex) {
            correcta = 0;
            System.out.println(ex.getMessage());
        }

        return correcta;
    }

    //--------------------------------------------------------------------------
    //-------- cambia el ancho de las columnas de una tabla en porcentajes
    //--------------------------------------------------------------------------
    public static void setAnchoColumnas(JTable tabla, double... porcentajes) {
        int colCount = tabla.getColumnModel().getColumnCount();
        if (colCount == 0 || porcentajes == null || porcentajes.length == 0) {
            return;
        }
        int limite = Math.min(colCount, porcentajes.length);
        double total = 0;
        int anchoTabla = tabla.getWidth();

        for (int i = 0; i < limite; i++) {
            total += porcentajes[i];
        }
        if (total <= 0) {
            return;
        }

        for (int i = 0; i < limite; i++) {
            TableColumn column = tabla.getColumnModel().getColumn(i);
            column.setPreferredWidth((int) (anchoTabla * (porcentajes[i] / total)));
        }
    }
    //--------------------------------------------------------------------------

    public String obtenerDato(String consulta) {
        String resultado = "";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(consulta);
            while (rs.next()) {
                resultado = rs.getString(1);
            }
            return resultado;
        } catch (Exception e) {
            return resultado;
        }
    }

    public String buscarDato(String tabla, String columnaDeseada, String campoBuscado, String valorBuscado) {
        String consulta = "SELECT " + columnaDeseada + " FROM " + tabla
                + " WHERE " + campoBuscado + " = '" + valorBuscado + "'";
        String resultado = "";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(consulta);
            while (rs.next()) {
                resultado = rs.getString(columnaDeseada);
            }
            return resultado;
        } catch (Exception e) {
            return resultado;
        }
    }

    public void seleccionar(String consulta, JComboBox box) {
        ArrayList<String> datos = new ArrayList<>();
        try {
            Statement ps = con.createStatement();
            ResultSet rs = ps.executeQuery(consulta);
            while (rs.next()) {
                datos.add(rs.getString(1));
            }
            if (!datos.isEmpty()) {
                datos.add(0, "Todos");
                DefaultComboBoxModel<String> cbm = new DefaultComboBoxModel<>(datos.toArray(new String[0]));
                box.setModel(cbm);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<ArrayList<String>> consultar(String consulta) {
        ArrayList<ArrayList<String>> datos = new ArrayList<>();
        try {
            Statement ps = con.createStatement();
            ResultSet rs = ps.executeQuery(consulta);
            ResultSetMetaData rsm = rs.getMetaData();
            while (rs.next()) {
                ArrayList<String> renglon = new ArrayList<>();
                for (int k = 1; k <= rsm.getColumnCount(); k++) {
                    renglon.add(rs.getString(k));
                }
                datos.add(renglon);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return datos;
    }

    public String[][] consultar2Array(String consulta) {
        ArrayList<ArrayList<String>> datos = consultar(consulta);
        String[][] resultado = null;
        if (!datos.isEmpty()) {
            resultado = new String[datos.size()][];
            for (int r = 0; r < datos.size(); r++) {
                ArrayList<String> ren = datos.get(r);
                resultado[r] = ren.toArray(new String[0]);
            }
        }
        return resultado;
    }

    // <editor-fold defaultstate="collapsed" desc="Funciones para el manejo de fechas">
    public String ObtenerFechaHora() {
        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH) + 1;
        int day = c.get(Calendar.DAY_OF_MONTH);
        int mHour = c.get(Calendar.HOUR_OF_DAY);
        int mMinute = c.get(Calendar.MINUTE);
        int mSecond = c.get(Calendar.SECOND);
        int mMili = c.get(Calendar.MILLISECOND);
        return year + "-" + month + "-" + day + " " + mHour + ":" + mMinute + ":" + mSecond + "." + mMili;
    }

    public String ObtenerFecha() {
        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH) + 1;
        int day = c.get(Calendar.DAY_OF_MONTH);
        return year + "-" + month + "-" + day;
    }

    public String ObtenerHora() {
        Calendar c = Calendar.getInstance();
        int mHour = c.get(Calendar.HOUR_OF_DAY);
        int mMinute = c.get(Calendar.MINUTE);
        int mSecond = c.get(Calendar.SECOND);
        int mMili = c.get(Calendar.MILLISECOND);
        return mHour + ":" + mMinute + ":" + mSecond + "." + mMili;
    }
    //</editor-fold>

    // <editor-fold defaultstate="collapsed" desc="Codigo para manejo de imágenes">
    public FileInputStream ImagenBytes(ImageIcon imagen) {
        FileInputStream res = null;
        if (imagen == null || imagen.getIconWidth() <= 0 || imagen.getIconHeight() <= 0) {
            return null;
        }
        try {
            Image img = imagen.getImage();
            BufferedImage buff = new BufferedImage(
                    imagen.getIconWidth(),
                    imagen.getIconHeight(),
                    BufferedImage.TYPE_INT_RGB
            );
            Graphics2D ig2 = buff.createGraphics();
            ig2.drawImage(img, 0, 0, null);
            ig2.dispose();

            String tmpDir = System.getProperty("java.io.tmpdir");
            File directorio = new File(tmpDir, "fsi_gym_tempo");
            directorio.mkdirs();
            File archivoAux = new File(directorio, "auxiliar.jpg");
            ImageIO.write(buff, "JPEG", archivoAux);
            res = new FileInputStream(archivoAux);
        } catch (IOException ex) {
            System.out.println(ex.toString());
        }
        return res;
    }

    public static Image escalarImagen(Image srcImg, int ancho, int alto) {
        int w = Math.max(1, ancho);
        int h = Math.max(1, alto);
        BufferedImage imagenEscalada = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = imagenEscalada.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(srcImg, 0, 0, w, h, null);
        g2.dispose();
        return imagenEscalada;
    }
}

class ImageRenderer extends DefaultTableCellRenderer {

    JLabel lbl = new JLabel();
    int ancho, alto;

    public ImageRenderer(int ancho, int alto) {
        lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        this.ancho = Math.max(1, ancho);
        this.alto = Math.max(1, alto);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {
        lbl.setIcon(null);
        lbl.setText("");
        if (value instanceof String) {
            lbl.setText((String) value);
        } else if (value instanceof ImageIcon icon && icon.getIconWidth() > 0) {
            ImageIcon nueva = new ImageIcon(Conexion.escalarImagen(icon.getImage(), ancho, alto));
            lbl.setIcon(nueva);
        }
        return lbl;
    }
}