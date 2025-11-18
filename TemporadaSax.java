import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class TemporadaSax extends DefaultHandler{

    String etiqueta = "";
    boolean esTemporada = false;

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        
        String cad = new String(ch, start, length);

        if(esTemporada){

            System.out.println("Temporada " + cad);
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

        if(etiqueta.equals("temporada")){
            
            esTemporada = false;
        }
    }

    @Override
    public void startDocument() throws SAXException {

    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        // TODO Auto-generated method stub
        super.startElement(uri, localName, qName, attributes);

        etiqueta = qName;

        if(etiqueta.equals("temporada")){

            esTemporada = true;
        }
    }
    
    
}
