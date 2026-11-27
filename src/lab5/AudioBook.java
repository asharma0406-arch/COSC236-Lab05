package lab5;

public class AudioBook implements Book{

	private String title;
	private boolean isAvailable;
	private int durationMinutes;
	
	public AudioBook(String title) {
		this.title = title;
		this.durationMinutes = 60;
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
		return "AudioBook: " + title + " (" + durationMinutes + ")";
	}
	

}
