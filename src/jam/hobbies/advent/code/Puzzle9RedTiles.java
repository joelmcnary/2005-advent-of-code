/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.awt.Point;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import jam.hobbies.advent.code.util.DefaultEdge;
import jam.hobbies.advent.code.util.Graph;
import jam.hobbies.advent.code.util.Node;
import jam.hobbies.advent.code.util.Range;

public class Puzzle9RedTiles {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
				"7,1",
				"11,1",
				"11,7",
				"9,7",
				"9,5",
				"2,5",
				"2,3",
				"7,3"
	});

	public static final String INPUT_FILE = "C:/test/AoCPuzzle9Input.txt";

	public static final class PointNode implements Node<PointNode> {
		private Point location;

		public PointNode(Point point) {
			this.location = point;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((this.location == null) ? 0 : this.location.hashCode());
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
			PointNode other = (PointNode) obj;
			if (this.location == null) {
				if (other.location != null)
					return false;
			} else if (!this.location.equals(other.location))
				return false;
			return true;
		}

		public Point getLocation() {
			return location;
		}

		public String toString() {
			return String.format("Point @ %s", location);
		}
	}

	public static final class RectangleEdge extends DefaultEdge<PointNode> {
		private Optional<Long> distance = Optional.ofNullable(null);

		public long getArea() {
			if (distance.isEmpty()) {
				distance = Optional.of(this.calculateArea());
			}
			return distance.get().longValue();
		}

		private Long calculateArea() {
			Point sourceLocation = this.getSourceNode().getLocation();
			Point targetLocation = this.getTargetNode().getLocation();

			long difX = sourceLocation.x - targetLocation.x;
			long difY = sourceLocation.y - targetLocation.y;

			// take into account that the numbers are inclusive in the area, not
			// exclusive
			long area = (1 + Math.abs(difX)) * (1 + Math.abs(difY));

			return Long.valueOf(area);
		}

		public String toString() {
			return String.format("[%s - %s]", this.getSourceNode().getLocation(), this.getTargetNode().getLocation());
		}
	}

	public static enum LineSegmentType {
		HORIZONTAL,
		VERTICAL;
	}

	public static final class OrthoganalLineSegment {
		Point start;
		Point end;

		private LineSegmentType type;

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((this.end == null) ? 0 : this.end.hashCode());
			result = prime * result + ((this.start == null) ? 0 : this.start.hashCode());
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
			OrthoganalLineSegment other = (OrthoganalLineSegment) obj;
			if (this.end == null) {
				if (other.end != null)
					return false;
			} else if (!this.end.equals(other.end))
				return false;
			if (this.start == null) {
				if (other.start != null)
					return false;
			} else if (!this.start.equals(other.start))
				return false;
			return true;
		}

		public OrthoganalLineSegment(Point start, Point finish) {
			this.start = start;
			this.end = finish;

			if (start.x == finish.x) {
				type = LineSegmentType.VERTICAL;
			} else if (start.y == finish.y) {
				type = LineSegmentType.HORIZONTAL;
			} else {
				throw new IllegalArgumentException("Orthogonal Line Segments must be horizontal or vertical");
			}

		}

		public boolean intersectsWith(OrthoganalLineSegment that) {
			if (this.type.equals(LineSegmentType.HORIZONTAL) && that.type.equals(LineSegmentType.HORIZONTAL)) {
				int thisY = this.start.y;
				int thatY = that.start.y;

				int thisMinX = Math.min(this.start.x, this.end.x);
				int thisMaxX = Math.max(this.start.x, this.end.x);
				int thatMinX = Math.min(that.start.x, that.end.x);
				int thatMaxX = Math.max(that.start.x, that.end.x);

				Range thisXRange = new Range(thisMinX, thisMaxX);
				Range thatXRange = new Range(thatMinX, thatMaxX);

				return thisY == thatY && thisXRange.overlaps(thatXRange);

			} else if (this.type.equals(LineSegmentType.VERTICAL) && that.type.equals(LineSegmentType.VERTICAL)) {
				int thisX = this.start.x;
				int thatX = that.start.x;

				int thisMinY = Math.min(this.start.y, this.end.y);
				int thisMaxY = Math.max(this.start.y, this.end.y);
				int thatMinY = Math.min(that.start.y, that.end.y);
				int thatMaxY = Math.max(that.start.y, that.end.y);

				Range thisYRange = new Range(thisMinY, thisMaxY);
				Range thatYRange = new Range(thatMinY, thatMaxY);

				return thisX == thatX && thisYRange.overlaps(thatYRange);
			} else if (this.type.equals(LineSegmentType.HORIZONTAL)) {
				int thatX = that.start.x;
				int thatMinY = Math.min(that.start.y, that.end.y);
				int thatMaxY = Math.max(that.start.y, that.end.y);

				int thisY = this.start.y;
				int thisMinX = Math.min(this.start.x, this.end.x);
				int thisMaxX = Math.max(this.start.x, this.end.x);

				return (thisMinX <= thatX && thisMaxX >= thatX && thatMinY <= thisY && thatMaxY >= thisY);
			} else {
				int thisX = this.start.x;
				int thisMinY = Math.min(this.start.y, this.end.y);
				int thisMaxY = Math.max(this.start.y, this.end.y);

				int thatY = that.start.y;
				int thatMinX = Math.min(that.start.x, that.end.x);
				int thatMaxX = Math.max(that.start.x, that.end.x);

				return (thatMinX <= thisX && thatMaxX >= thisX && thisMinY <= thatY && thisMaxY >= thatY);
			}
		}

		public String toString() {
			return String.format("|%s - %s|", this.start, this.end);
		}

		public boolean containsPoint(Point point) {
			if(this.type.equals(LineSegmentType.HORIZONTAL) && point.y == this.start.y) {
				Range aRange = new Range(this.start.x, this.end.x);
				if(aRange.contains(point.x)) {
					return true;
				}
			}else if(this.type.equals(LineSegmentType.VERTICAL) && point.x == this.start.x) {
				Range aRange = new Range(this.start.y, this.end.y);
				if(aRange.contains(point.y)) {
					return true;
				}
			}

			return false;
		}
	}
	
	public static final class LineSegmentPointIterator implements Iterable<Point>, Iterator<Point>{
		
		private int constantCoord;
		private int variableCoord;
		private int startVar;
		private int endVar;
		private LineSegmentType type;
		
		public LineSegmentPointIterator(OrthoganalLineSegment segment){
			this.type = segment.type;
			if(type.equals(LineSegmentType.HORIZONTAL)) {
				constantCoord = segment.start.y;
				startVar = Math.min(segment.start.x, segment.end.x);
				endVar = Math.max(segment.start.x, segment.end.x);
			} else {
				constantCoord = segment.start.x;
				startVar = Math.min(segment.start.y, segment.end.y);
				endVar = Math.max(segment.start.y, segment.end.y);
			}			
			
			variableCoord = startVar-1;
		}
		
		public boolean hasNext() {
			return variableCoord < endVar;
		}
		
		public Point next() {
			++variableCoord;
			if(type.equals(LineSegmentType.HORIZONTAL)) {
				return new Point(variableCoord, constantCoord);
			} else {
				return new Point(constantCoord, variableCoord);				
			}
			
		}

		@Override
		public Iterator<Point> iterator() {
			return this;
		}
		
	}
	

	public static void main(String argv[]) throws IOException {
		List<String> input = TEST_DATA;
		if (argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readAllLines(Path.of(inputFile));
		} else if (new File(INPUT_FILE).exists()) {
			String inputFile = INPUT_FILE;
			input = Files.readAllLines(Path.of(inputFile));
		}
		process(input);
	}

	private static void process(List<String> input) {
		Set<OrthoganalLineSegment> boundingSegments = new HashSet<>();
		Graph<PointNode, RectangleEdge> g = buildRedTileGraph(input, boundingSegments);
		List<RectangleEdge> allEdges = new ArrayList<>(g.getEdges());
		Collections.sort(allEdges, Comparator.comparing(RectangleEdge::getArea).reversed());
		getTopArea(allEdges);
		getTopAreaOfEntirelyGreenTiles(allEdges, boundingSegments);
	}

	private static void getTopArea(List<RectangleEdge> allEdges) {
		RectangleEdge topEdge = allEdges.get(0);
		System.out.printf("Largest area is %s from (%s) to (%s)%n", String.valueOf(topEdge.getArea()),
				topEdge.getSourceNode(), topEdge.getTargetNode());

	}

	private static void getTopAreaOfEntirelyGreenTiles(List<RectangleEdge> allEdges,
			Set<OrthoganalLineSegment> allBoundingSegments) {
		for (RectangleEdge rectangle : allEdges) {
			System.out.println("...Testing rectangle of area " + rectangle.getArea());
			if (isRectangleAllGreen(rectangle, allBoundingSegments)) {
				System.out.printf("Largest all red/green area is %s from (%s) to (%s)%n", String.valueOf(rectangle.getArea()),
						rectangle.getSourceNode(), rectangle.getTargetNode());
				return;
			}
		}
		System.out.printf("No all red/green rectangle found!");

	}


	//If the perimeter of the rectangle is all green/red, then the interior must be
	//since the closed loop would have to cross the perimeter of the rectangle to
	//get inside the rectangle.
	//There is no ned to check the entire area of the rectangle
	private static boolean isRectangleAllGreen(RectangleEdge rectangle,
			Set<OrthoganalLineSegment> allBoundarySegments) {

		int startPointX = Math.min(rectangle.getSourceNode().getLocation().x, rectangle.getTargetNode().getLocation().x);
		int startPointY = Math.min(rectangle.getSourceNode().getLocation().y, rectangle.getTargetNode().getLocation().y);


		int terminalPointX = Math.max(rectangle.getSourceNode().getLocation().x,
				rectangle.getTargetNode().getLocation().x);
		int terminalPointY = Math.max(rectangle.getSourceNode().getLocation().y,
				rectangle.getTargetNode().getLocation().y);


		Point upperLeft = new Point(startPointX, startPointY);
		Point upperRight = new Point(startPointX, terminalPointY);
		Point lowerLeft = new Point(terminalPointX, startPointY);
		Point lowerRight = new Point(terminalPointX, terminalPointY);


		OrthoganalLineSegment top = new OrthoganalLineSegment(upperLeft, upperRight);
		OrthoganalLineSegment left = new OrthoganalLineSegment(upperLeft, lowerLeft);
		OrthoganalLineSegment right = new OrthoganalLineSegment(upperRight, lowerRight);
		OrthoganalLineSegment bottom = new OrthoganalLineSegment(lowerLeft, lowerRight);


		boolean valid = true;
		valid = valid && checkLineSegment(top, allBoundarySegments);
		valid = valid && checkLineSegment(left, allBoundarySegments);
		valid = valid && checkLineSegment(right, allBoundarySegments);
		valid = valid && checkLineSegment(bottom, allBoundarySegments);

		return valid;
	}

	private static boolean checkLineSegment(OrthoganalLineSegment lineSegment,
			Set<OrthoganalLineSegment> allBoundarySegments) {
		LineSegmentPointIterator iter = new LineSegmentPointIterator(lineSegment);
		for(Point p : iter) {
			if(!checkPoint(p, allBoundarySegments)) {
				return false;
			}
		}
		return true;
	}


	private static boolean checkPoint(Point testPoint, Set<OrthoganalLineSegment> allBoundarySegments) {
		Point yAxisPoint = new Point(0, testPoint.y);
		// The assumpution is that the polygon is entirely in the first
		// quadrant
		// and as such a line segment extending from the test point to the
		// y-axis
		// functions exactly as a ray
		//Points on the boundary are valid
		if(!isPointOnBoundary(testPoint, allBoundarySegments)) {

			OrthoganalLineSegment testRay = new OrthoganalLineSegment(yAxisPoint, testPoint);
			int boundarySegmentsCrossed = 0;
			// Since ou r test ray is horizontal, we only need to test against
			// the vertical segments
			for (OrthoganalLineSegment testSegment : allBoundarySegments) {
				if (testRay.intersectsWith(testSegment)) {
					++boundarySegmentsCrossed;
				}
			}
			// If we cross an even number of boundaries, the point is outside
			// the bounded curve and thus is not red/green
			// If we cross an odd number of boundaries, the point is inside
			// the bounded curve and this is red/green
			// Any point failure results in the whole rectangle being invalid
			if (boundarySegmentsCrossed % 2 == 0) {
				return false;
			}
		}
		// All points have to be valid to make it here.
		return true;

	}

	private static boolean isPointOnBoundary(Point point, Set<OrthoganalLineSegment> boundarySegments) {
		for(OrthoganalLineSegment boundarySegment : boundarySegments) {
			if(boundarySegment.containsPoint(point)) {
				return true;
			}
		}
		return false;
	}

	private static Graph<PointNode, RectangleEdge> buildRedTileGraph(List<String> input,
			Set<OrthoganalLineSegment> boundingSegments) {
		Graph<PointNode, RectangleEdge> g = new Graph<>(RectangleEdge.class);
		Set<PointNode> existingNodes = new HashSet<>();

		Point firstPoint = null;
		Point previousPoint = null;
		Point currentPoint = null;
		for (String line : input) {
			currentPoint = readPoint(line);
			if (previousPoint == null) {
				firstPoint = currentPoint;
			} else {
				boundingSegments.add(new OrthoganalLineSegment(previousPoint, currentPoint));
			}
			PointNode newBox = new PointNode(currentPoint);
			g.addNode(newBox);
			for (PointNode existing : existingNodes) {
				g.addEdge(newBox, existing);
			}
			existingNodes.add(newBox);
			previousPoint = currentPoint;
		}

		boundingSegments.add(new OrthoganalLineSegment(currentPoint, firstPoint));

		return g;
	}

	private static Point readPoint(String line) {
		String[] pos = line.split(",");

		int x = Integer.parseInt(pos[0]);
		int y = Integer.parseInt(pos[1]);
		return new Point(x, y);
	}
}
