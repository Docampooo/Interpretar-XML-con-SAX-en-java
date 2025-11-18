import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class Clasificacion extends DefaultHandler {

    String etiqueta = "";

    int contPartidos = 0;

    String equipoLocal = "";
    boolean esEquipoLocal = false;

    String equipoVisitante = "";
    boolean esEquipoVisitante = false;

    String clasificacion = "";
    boolean esClasificacion = false;

    boolean esNombre = false;

    boolean encontrado = false;

    int cont = 0;

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        // TODO Auto-generated method stub
        super.characters(ch, start, length);

        String cad = new String(ch, start, length);

        // Solo se establece el valor para el tercer partido
        if (esEquipoLocal && contPartidos == 3) {
            equipoLocal = cad;
        }

        if (esEquipoVisitante && contPartidos == 3) {
            equipoVisitante = cad;
        }

        if (esNombre && (cad.equals(equipoLocal) || cad.equals(equipoVisitante))) {
            encontrado = true;
        }

        if (esClasificacion && encontrado) {

            clasificacion = cad;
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

        if (qName.equals("equipolocal")) {
            esEquipoLocal = false;
        }

        if (qName.equals("equipovisitante")) {
            esEquipoVisitante = false;
        }

        if (qName.equals("name")) {
            esNombre = false;
        }

        if (qName.equals("rank")) {
            esClasificacion = false;
        }

        if (qName.equals("team")) {

            if (encontrado) {
                if (cont == 0) {
                    System.out.println(String.format("Equipo: %s, Clasificacion: %s", equipoLocal, clasificacion));
                    cont++;
                } else {
                    System.out.println(String.format("Equipo: %s, Clasificacion: %s", equipoVisitante, clasificacion));
                }
                encontrado = false;
            }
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

        if (etiqueta.equals("evento")) {// contador de los partidos
            contPartidos++;
        }

        if (etiqueta.equals("equipolocal")) {
            esEquipoLocal = true;
        }

        if (etiqueta.equals("equipovisitante")) {
            esEquipoVisitante = true;
        }

        if (etiqueta.equals("name")) {
            esNombre = true;
        }

        if (etiqueta.equals("rank")) {
            esClasificacion = true;
        }
    }
}
