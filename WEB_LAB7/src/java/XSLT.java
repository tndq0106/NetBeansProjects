/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */
import java.io.File;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class XSLT {

    public static void main(String[] args) throws Exception {
        // Create the transformer factory
        TransformerFactory factory = TransformerFactory.newInstance();

        // Create a transformer for the XSLT stylesheet
        Source xslt = new StreamSource(new File("src/java/bookcsv.xsl"));
        Transformer transformer = factory.newTransformer(xslt);

        // Create a source for the XML input document
        Source xml = new StreamSource(new File("web/ex6/book.xml"));

        // Create a result for the transformed output
        Result result = new StreamResult(new File("web/ex6/ex6.csv"));

        // Apply the transformation
        transformer.transform(xml, result);
    }
}


