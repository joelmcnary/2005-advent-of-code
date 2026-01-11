/*
 * Created on Dec 15, 2025
 */
package jam.hobbies.advent.code.util;

public class ThreeDPoint {
	private int x;
	private int y;
	private int z;
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + this.x;
		result = prime * result + this.y;
		result = prime * result + this.z;
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ThreeDPoint other = (ThreeDPoint) obj;
		if (this.x != other.x)
			return false;
		if (this.y != other.y)
			return false;
		if (this.z != other.z)
			return false;
		return true;
	}
	public ThreeDPoint(int x, int y, int z) {
		super();
		this.x = x;
		this.y = y;
		this.z = z;
	}
	public int getX() {
		return this.x;
	}
	public int getY() {
		return this.y;
	}
	public int getZ() {
		return this.z;
	}
	
	public String toString() {
		return String.format("[%d, %d, %d]", x, y , z );
	}
	
	public double distanceTo(ThreeDPoint that) {
		
		double xDif = (double)this.x - (double)that.x;
		double yDif = (double)this.y - (double)that.y;
		double zDif = (double)this.z - (double)that.z;
		
		double distance = Math.sqrt((xDif*xDif) + (yDif*yDif) + (zDif*zDif));
		return distance;
	}
	

}
