import java.util.ArrayList;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class PartidoMasGoles extends DefaultHandler{

    String etiqueta = "";

    int contGoles = 0;
    boolean esGoles = false;

    boolean esEquipo = false;

    boolean esNombre = false;
    String nombreEquipo = "";

    ArrayList<String> datos = new ArrayList<>();


    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        String cad = new String(ch, start, length);

        if(esNombre){
            nombreEquipo = cad;
        }

        if(esGoles){
            contGoles = Integer.parseInt(cad);

            String dato = String.format("%s:%d", nombreEquipo,contGoles);
            datos.add(dato);
        }


    }

    @Override
    public void endDocument() throws SAXException {
        
        int goles = 0;
        
        for (String s : datos) {
            
            String[] linea = s.split(":");

            if(Integer.parseInt(linea[1]) > goles){

                goles = Integer.parseInt(linea[1]);
                nombreEquipo = linea[0];
            }
        }

        System.out.println(String.format("El equipo que ha marcado mas goles es: %s, que ha marcado: %d goles!", nombreEquipo, goles));
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        // TODO Auto-generated method stub
        super.endElement(uri, localName, qName);

        if(qName.equals("team")){
            esEquipo = false;
        }
        
        if(qName.equals("name")){
            esNombre = false;
        }

        if(qName.equals("goals_scored")){
            esGoles = false;
        }
    }

    @Override
    public void startDocument() throws SAXException {
        // TODO Auto-generated method stub
        super.startDocument();
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        // TODO Auto-generated method stub
        super.startElement(uri, localName, qName, attributes);

        etiqueta = qName;

        if(etiqueta.equals("team")){
            esEquipo = true;
        }

        if(etiqueta.equals("name")){
            esNombre = true;
        }

        if(etiqueta.equals("goals_scored")){
            esGoles = true;
        }
    }
    

}
