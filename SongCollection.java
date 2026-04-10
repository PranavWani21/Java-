package labPractice;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SongCollection {
	public static List<Songs> add(List<Songs> songs, Songs s1){
		int flag=1;
		for(Songs s:songs) {
			if(s.getSno() == s1.getSno()) {
				flag=0;
			}
		}
		if(flag==1) {
		songs.add(s1);
		}
		return songs;
	}
	
	public static void display(List<Songs> song) {
		for(Songs s: song) {
			System.out.println(s);
		}
	}
	
	public static void main(String[] args) {
		List<Songs> songs = new ArrayList<Songs>();
		songs=add(songs,new Songs(11,"hanuman chalisa",List.of("gulshan kumar","t series","youtube"),LocalDate.of(2012, 07, 21),5));
		songs=add(songs,new Songs(9,"ramayan",List.of("doordarshan","dd national"),LocalDate.of(2014, 03,12),5));
		
		display(songs);
		
		System.out.println("------------remove--------------");
		songs.removeIf((e)->e.getSno()==9);
		songs.forEach(System.out::println);
		
		songs=add(songs,new Songs(9,"ramayan",List.of("doordarshan","dd national"),LocalDate.of(2014, 03,12),5));
		
		System.out.println("--------------update------------------");
		Stream<Songs> stream = songs.stream();
		stream.filter((e)->e.getSno()==9).findFirst().ifPresent((e)->e.setTitle("mahabharat"));
		songs.forEach(System.out::println);
		
		System.out.println("---------------sort ny sno-----------------------");
		Stream<Songs> stream1 = songs.stream();
		stream1.sorted().forEach(System.out::println);
		
		System.out.println("---------------sort by title-----------------------");
		stream = songs.stream();
		Comparator<Songs> bytitle = Comparator.comparing(Songs::getTitle);
		stream.sorted(bytitle).forEach(System.out::println);
		
		System.out.println("---------------filtr by year-----------------------");
		stream = songs.stream();
		stream.filter((s)->s.getRyear().getYear() == 2012).forEach(System.out::println);;
		
		System.out.println("---------------filtr by artist-----------------------");
		stream=songs.stream();
		List<Songs> byartist=stream.filter((s)->s.getArtist().contains("doordarshan")).collect(Collectors.toList());
		byartist.forEach(System.out::println);
		
		System.out.println("---------------group by title and release year-----------------------");
		stream=songs.stream();
		Map<String,Integer> mapty=stream.collect(Collectors.toMap(Songs::getTitle, s->s.getRyear().getYear()));
		System.out.println(mapty);
		
		songs=add(songs,new Songs(20,"movies",List.of("horror","roman","drama"),LocalDate.of(2017, 11, 07),3));
		System.out.println("---------------min and max rating-----------------------");
		stream=songs.stream();
		Comparator<Songs> byrating=Comparator.comparing(Songs::getRating);
		Optional<Songs> min=stream.min(byrating);
		min.ifPresent(System.out::println);
		
		stream=songs.stream();
		Optional<Songs> max=stream.max(byrating);
		max.ifPresent(System.out::println);
		
		}
	}

