import javax.swing.*;
import java.awt.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.OutputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ClienteSensores extends JFrame {

    JTextField idField;
    JTextField tipoField;
    JTextField unidadField;
    JTextField rangoField;

    String API_URL = "http://localhost:3002/sensores";

    public ClienteSensores(){

        setTitle("Cliente Sensores");
        setSize(500,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6,2));

        add(new JLabel("ID"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Tipo"));
        tipoField = new JTextField();
        add(tipoField);

        add(new JLabel("Unidad Medida"));
        unidadField = new JTextField();
        add(unidadField);

        add(new JLabel("Rango"));
        rangoField = new JTextField();
        add(rangoField);

        JButton crearBtn = new JButton("Crear Sensor");
        crearBtn.addActionListener(e -> crearSensor());
        add(crearBtn);

        JButton consultarBtn = new JButton("Consultar Sensores");
        consultarBtn.addActionListener(e -> obtenerSensores());
        add(consultarBtn);

        JButton actualizarBtn = new JButton("Actualizar Sensor");
        actualizarBtn.addActionListener(e -> actualizarSensor());
        add(actualizarBtn);

        JButton eliminarBtn = new JButton("Eliminar Sensor");
        eliminarBtn.addActionListener(e -> eliminarSensor());
        add(eliminarBtn);

        setVisible(true);
    }

    // POST crear sensor
    void crearSensor(){
        try{

            URL url = new URL(API_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type","application/json");
            conn.setDoOutput(true);

            String json = "{"
            + "\"id\":" + idField.getText() + ","
            + "\"tipo\":\"" + tipoField.getText() + "\","
            + "\"unidad_medida\":\"" + unidadField.getText() + "\","
            + "\"rango\":\"" + rangoField.getText() + "\""
            + "}";

            OutputStream os = conn.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();

            int responseCode = conn.getResponseCode();

            if(responseCode == 200 || responseCode == 201){
                JOptionPane.showMessageDialog(this,"Sensor creado correctamente");
            }else{
                JOptionPane.showMessageDialog(this,"Error al crear sensor: " + responseCode);
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // GET consultar sensores
    void obtenerSensores(){
        try{

            URL url = new URL(API_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            String linea;
            String respuesta = "";

            while((linea = reader.readLine()) != null){
                respuesta += linea;
            }

            reader.close();

            JOptionPane.showMessageDialog(this,respuesta);

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // PUT actualizar sensor
    void actualizarSensor(){
        try{

            URL url = new URL(API_URL + "/" + idField.getText());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("PUT");
            conn.setRequestProperty("Content-Type","application/json");
            conn.setDoOutput(true);

            String json = "{"
            + "\"id\":" + idField.getText() + ","
            + "\"tipo\":\"" + tipoField.getText() + "\","
            + "\"unidad_medida\":\"" + unidadField.getText() + "\","
            + "\"rango\":\"" + rangoField.getText() + "\""
            + "}";

            OutputStream os = conn.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();

            int responseCode = conn.getResponseCode();

            if(responseCode == 200){
                JOptionPane.showMessageDialog(this,"Sensor actualizado correctamente");
            }else{
                JOptionPane.showMessageDialog(this,"Error al actualizar sensor");
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // DELETE eliminar sensor
    void eliminarSensor(){
        try{

            URL url = new URL(API_URL + "/" + idField.getText());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("DELETE");

            int responseCode = conn.getResponseCode();

            if(responseCode == 200){
                JOptionPane.showMessageDialog(this,"Sensor eliminado correctamente");
            }else{
                JOptionPane.showMessageDialog(this,"Error al eliminar sensor");
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        new ClienteSensores();
    }
}