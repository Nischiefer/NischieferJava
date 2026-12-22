package interface_Practice;
//9. Write a Java program to create an interface Searchable with a method search(String keyword) 
//that searches for a given keyword in a text document. Create two classes Document and WebPage that 
//implement the Searchable interface and provide their own implementations of the search() method.

interface Searchable{
	void search(String keyword);
}

class Document implements Searchable{
	
	private String content;
	
	Document(String content){
		this.content = content;
	}
	
	@Override
	public void search(String keyword) {
		if(content.toLowerCase().contains(keyword.toLowerCase())) {
			System.out.println("Document: Keyword '" + keyword+ "' found!!!");
		}else {
			System.out.println("Document: Keyword '" + keyword+ "' Bhetena!!!");
			
		}
		
	}
	
}
class Webpage implements Searchable{
	private String url,htmlContent;
	
	Webpage(String url,String htmlContent){
		this.url = url;
		this.htmlContent = htmlContent;
	}
	
	@Override
	public void search(String keyword) {
		if(htmlContent.toLowerCase().contains(keyword.toLowerCase())) {
			System.out.println("Webpage (" +url + ") Keyword: '"+ keyword+ "' found!!!");
			
		}else {
			System.out.println("Webpage (" +url + ") Keyword: '"+ keyword+ "' Bhetena!!!!");
			
		}
		
	}
	
}


public class Q9Search {
	public static void main(String[] args) {
		Searchable doc = new Document("Java is an amazing Language!!");
		Searchable web = new Webpage("https://1123.com","Python is not Bad eyy!!!");
		
		doc.search("Java");
		doc.search("Python");
		
		web.search("Python");
		doc.search("boring");
	}

}
