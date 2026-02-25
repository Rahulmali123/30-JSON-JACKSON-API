package in.ashokit.binding;

import java.io.File;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JavaToJsonConverter {

    public static void main(String[] args) throws Exception 
    {
    	
    	Author author=new Author();
    	
    	author.setAuthorName("Rod Johnson");
    	author.setAuthorEmail("rod@gmail.com");
    	author.setAuthorPhno(9049512140l);
    	
    	
    	// java Obj 
        Book book = new Book();
        book.setId(101);
        book.setName("Spring");
        book.setPrice(450.00);
        book.setAuthor(author);
        ObjectMapper mapper = new ObjectMapper();
        
        // java obj convert json store book.json
        mapper.writeValue(new File("book.json"), book);

        System.out.println("Conversion Completed.....!");
    }
}
