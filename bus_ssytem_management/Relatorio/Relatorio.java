
package bus_ssytem_management.Relatorio;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.CMYKColor;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JOptionPane;

public class Relatorio {
    
    public static void main(String[] args) throws FileNotFoundException, DocumentException, IOException {
        
    }
    
 public void ImprimirRelatorio(String ID,String nome,String destino,String horario,String data,String transportadora
         ,String lugar,String valor){
     try {
       com.itextpdf.text.Rectangle pageSize = new com.itextpdf.text.Rectangle(420, 300);
                pageSize.setBackgroundColor(new BaseColor(232,241,245));
                
       Document document = new Document(pageSize);
        PdfWriter writer = PdfWriter.getInstance((com.itextpdf.text.Document) document, new FileOutputStream("Bilhete.pdf"));
        document.open();
        
        Paragraph paragraph,paragraph1,paragraph2,paragraph3,paragraph4,paragraph5,paragraph6,paragraph7,paragraph8,paragraph9;  
        paragraph = new Paragraph();
        paragraph1 = new Paragraph();
        paragraph2 = new Paragraph();
        paragraph3 = new Paragraph();
        paragraph4 = new Paragraph();
        paragraph5 = new Paragraph();
        paragraph6 = new Paragraph();
        paragraph7 = new Paragraph();
        paragraph8 = new Paragraph();
        paragraph9 = new Paragraph();
        paragraph.add(new Chunk("SIG",FontFactory.getFont(FontFactory.COURIER_OBLIQUE, 22, Font.BOLD, new CMYKColor(0, 0, 255, 0))));
        paragraph.add(new Chunk("TROPA",FontFactory.getFont(FontFactory.COURIER_OBLIQUE, 22, Font.BOLD,new BaseColor(183,85,82))));
        
        PdfPTable table = new PdfPTable(2); 
                  
        table.setWidthPercentage(115); 
        table.setSpacingBefore(10f); 
        table.setSpacingAfter(10f); 
        
        float[] columnWidths = {10f, 10f};
        table.setWidths(columnWidths);
        
        
        Chunk chunkID = new Chunk(ID,FontFactory.getFont(FontFactory.COURIER_BOLD, 11, Font.PLAIN, new BaseColor(239,127,157)));
        Chunk chunkNome = new Chunk(nome,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57)));
        Chunk chunkDestino = new Chunk(destino,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57)));
        Chunk chunkHorario = new Chunk(horario,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57)));
        Chunk chunkData = new Chunk(data,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57)));
        Chunk chunkTransportadora= new Chunk(transportadora,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57)));
        Chunk chunkLugar = new Chunk(lugar,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57)));
        Chunk chunkValor = new Chunk(valor,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57)));
        
        
        paragraph2.add(new Chunk("ID: "+chunkID,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN, new BaseColor(6,50,57))));
        paragraph3.add(new Chunk("Nome: "+chunkNome,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN,new BaseColor(6,50,57))));
        paragraph4.add(new Chunk("Destino: "+chunkDestino,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN,new BaseColor(6,50,57))));
        paragraph5.add(new Chunk("Horário: "+chunkHorario,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN,new BaseColor(6,50,57))));
        paragraph6.add(new Chunk("Data: "+chunkData,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN,new BaseColor(6,50,57))));
        paragraph7.add(new Chunk("Transportadora: "+chunkTransportadora,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN,new BaseColor(6,50,57))));
        paragraph8.add(new Chunk("Lugar NO.: "+chunkLugar,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN,new BaseColor(6,50,57))));
        paragraph9.add(new Chunk("Valor: "+chunkValor,FontFactory.getFont(FontFactory.COURIER_BOLD, 10, Font.PLAIN,new BaseColor(6,50,57))));
        
        com.itextpdf.text.Image image = com.itextpdf.text.
           Image.getInstance("src\\ICONS\\TICKET-BUS.png");
      
        PdfPCell c1 = new PdfPCell(image, false);
               //  c1.setBackgroundColor(new BaseColor(236,230,230));
                 c1.setBorder(0);
                 c1.setFixedHeight(50);
                 c1.setRowspan(9);
                 
                 //c1.setColspan(2);
                 
        PdfPCell c2 = new PdfPCell();
                 c2.setBorder(0);
                 c2.setFixedHeight(20);
                 c2.addElement(paragraph2);
                 c2.setNoWrap(false);
         
        PdfPCell c3 = new PdfPCell();
                 c3.setBorder(0);
                 c3.setFixedHeight(20);
                 c3.addElement(paragraph3);
         
        PdfPCell c4 = new PdfPCell();
                 c4.setBackgroundColor(new BaseColor(193,189,189));
                 c4.setBorder(0);
                 c4.setFixedHeight(20);
          
        PdfPCell c5 = new PdfPCell();
                 c5.setBorder(0);
                 c5.setFixedHeight(20);
                 c5.addElement(paragraph4);
         
        PdfPCell c6 = new PdfPCell();
                 c6.setBackgroundColor(new BaseColor(193,189,189));
                 c6.setBorder(0);
                 c6.setFixedHeight(20);
          
        PdfPCell c7 = new PdfPCell();
                 c7.setBorder(0);
                 c7.setFixedHeight(20);
                 c7.addElement(paragraph5);
                 //c7.setBorderWidthLeft(50);
                 //c7.setColspan(2);
                // 
                // c7.se
         
        PdfPCell c8 = new PdfPCell();
                 c8.setBackgroundColor(new BaseColor(193,189,189));
                 c8.setBorder(0);
                 c8.setFixedHeight(20);
          
        PdfPCell c9 = new PdfPCell();
                 c9.setBorder(0);
                 c9.setFixedHeight(20);
                 c9.addElement(paragraph6);
         
        PdfPCell c10 = new PdfPCell();
                 c10.setBackgroundColor(new BaseColor(193,189,189));
                 c10.setBorder(0);
                 c10.setFixedHeight(20);
          
        PdfPCell c11 = new PdfPCell();
                 c11.setBorder(0);
                 c11.setFixedHeight(20);
                 c11.addElement(paragraph7);
                 c11.setNoWrap(false);
                 
        PdfPCell c12 = new PdfPCell();
                 c12.setBackgroundColor(new BaseColor(193,189,189));
                 c12.setBorder(0);
                 c12.setFixedHeight(20);
          
        PdfPCell c13 = new PdfPCell();
                 c13.setBorder(0);
                 c13.setFixedHeight(20);
                 c13.addElement(paragraph8);
        
       PdfPCell c14 = new PdfPCell();
                 c14.setBackgroundColor(new BaseColor(193,189,189));
                 c14.setBorder(0);
                 c14.setFixedHeight(20);
          
        PdfPCell c15 = new PdfPCell();
                 c15.setBorder(0);
                 c15.setFixedHeight(20);
                 c15.addElement(paragraph9);
              
        PdfPCell c16 = new PdfPCell();
                 c16.setBackgroundColor(new BaseColor(193,189,189));
                 c16.setBorder(0);
                 c16.setFixedHeight(20);
        table.addCell(c2);
        table.addCell(c1);
        table.addCell(c3);
        table.addCell(c5);
        table.addCell(c7);
        table.addCell(c9);
        table.addCell(c11);
        table.addCell(c13);
        table.addCell(c15);
        paragraph.add(table);
        document.add(paragraph);
        
        document.close();
        Desktop desktop = null;
                
        if(Desktop.isDesktopSupported()){
            desktop = Desktop.getDesktop();
            desktop.open(new File("Bilhete.pdf"));
       }  
    }
    catch(FileNotFoundException fne){
      JOptionPane.showMessageDialog(null,"Falha ao imprimir o bilhete!");
    }catch(IOException io){
      JOptionPane.showMessageDialog(null,"Falham ao imprimir o bilhete!");
    }catch(DocumentException de){
      JOptionPane.showMessageDialog(null,"Falh ao imprimir o bilhete!");
    }
  }
}







