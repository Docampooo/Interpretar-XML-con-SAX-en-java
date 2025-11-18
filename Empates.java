import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class Empates extends DefaultHandler{

    String etiqueta = "";

    boolean esEquipo = false;

    //nombre equipo que mas ha empatado
    String nombre = "";

    //nombre de cada Equipo
    String nombreEquipo = "";
    boolean esNombre = false;

    //Empates generales, el que mas ha empatado
    int contEmpates = 0;

    //empates de cada equipo
    int empates = 0;
    boolean esEmpate = false;



    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        // TODO Auto-generated method stub
        super.characters(ch, start, length);

        String cad = new String(ch, start, length);

        if(esNombre){
            nombreEquipo = cad;
        }

        if(esEmpate){
            empates = Integer.parseInt(cad);

            if(empates > contEmpates){
                contEmpates = empates;
                nombre = nombreEquipo;
            }
        }
    }

    @Override
    public void endDocument() throws SAXException {
        // TODO Auto-generated method stub
        super.endDocument();

        System.out.println(String.format("El equipo que mas ha empatado es: %s, que ha empatado %d partidos!", nombre, contEmpates));
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        // TODO Auto-generated method stub
        super.endElement(uri, localName, qName);

        if(qName.equals("team")){
            esEquipo = false;
        }

        if(etiqueta.equals("name")){
            esNombre = false;
        }

        if(etiqueta.equals("drawn")){
            esEmpate = false;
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

        if(etiqueta.equals("drawn")){
            esEmpate = true;
        }
    }
    

}
