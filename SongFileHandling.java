package labPractice;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SongFileHandling {
	public static void main(String[] args) {
		File f = new File("song.txt");
		List<Songs> song = new ArrayList<Songs>();
		song.add(new Songs(101,"movies", List.of("youtube"),LocalDate.of(2026,9,23),4 ));
		
		// write into file
		try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(f))){
			for(Songs s: song) {
				out.writeObject(s);
			}
		}
		catch(IOException e) {
			System.out.println(e);
		}
		
		try(ObjectInputStream in =new ObjectInputStream(new FileInputStream(f))){
			while(true) {
				try {
					Songs s=(Songs)in.readObject();
					System.out.println(s);
				}
				catch(EOFException e) {
					System.out.println(e);
				}
			}
		}
		catch(IOException e) {
			System.out.println(e);
		}
		
	}
	
	
}
