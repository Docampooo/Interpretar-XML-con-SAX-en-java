import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class EquiposYFechas extends DefaultHandler{

    String etiqueta = "";

    String equipoLocal = "";
    String equipoVisitante = "";

    String fecha = "";

    boolean esPartido = false;

    boolean esEquipoLocal = false;
    boolean esEquipoVisitante = false;

    boolean esFecha = false;

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        // TODO Auto-generated method stub
        super.characters(ch, start, length);

        String cad = new String(ch, start, length);

        if(esFecha){
            fecha = cad;
        }

        if(esEquipoLocal){
            equipoLocal = cad;
        }

        if(esEquipoVisitante){
            equipoVisitante = cad;
        }
    }

    @Override
    public void endDocument() throws SAXException {
        // TODO Auto-generated method stub
        super.endDocument();
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        // TODO Auto-generated method stub
        super.endElement(uri, localName, qName);

        if(qName.equals("evento")){
            System.out.println(String.format("Fecha: %s\tLocal: %s Visitante: %s", fecha, equipoLocal, equipoVisitante));
            System.out.println();
        }

        if(etiqueta.equals("fecha")){
            esFecha = false;
        }

        if(etiqueta.equals("equipolocal")){
            esEquipoLocal = false;
        }

        if(etiqueta.equals("equipovisitante")){
            esEquipoVisitante = false;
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

        if(etiqueta.equals("evento")){

            fecha = "";

            equipoLocal = "";
            equipoVisitante = "";
        }

        if(etiqueta.equals("fecha")){
            esFecha = true;
        }

        if(etiqueta.equals("equipolocal")){
            esEquipoLocal = true;
        }

        if(etiqueta.equals("equipovisitante")){
            esEquipoVisitante = true;
        }
    }
    

}
