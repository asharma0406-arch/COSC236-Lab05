package lab5;

public class EBook implements Book{

	private String title;
	private boolean isAvailable;
	private String fileFormat;
	
	public EBook(String title, String fileFormat) {
		this.title = title;
		this.fileFormat = fileFormat;
		this.isAvailable = true;
		
	}
	@Override
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	@Override
	public boolean getIsAvailable() {
		// TODO Auto-generated method stub
		return isAvailable;
	}

	@Override
	public String getTitle() {
		// TODO Auto-generated method stub
		return title;
	}
	
	public String toString() {
		return "EBook: " + title + " (" + fileFormat + ")";
	}
}
