/*
 * Created on Dec 5, 2025
 */
package jam.hobbies.advent.code;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import jam.hobbies.advent.code.util.AdjacencySystem;
import jam.hobbies.advent.code.util.Edge;
import jam.hobbies.advent.code.util.Graph;
import jam.hobbies.advent.code.util.GraphUtil;
import jam.hobbies.advent.code.util.Node;
import jam.hobbies.advent.code.util.RationalNumber;

public class Puzzle11DataFlow {

	public static final List<String> TEST_DATA = Arrays.asList(new String[] {
//				"aaa: you hhh",
//				"you: bbb ccc",
//				"bbb: ddd eee",
//				"ccc: ddd eee fff",
//				"ddd: ggg",
//				"eee: out",
//				"fff: out",
//				"ggg: out",
//				"hhh: ccc fff iii",
//				"iii: out",
	});

	public static final List<String> TEST_DATA_PART_TWO = Arrays.asList(new String[] {
//				"svr: aaa bbb",
//				"aaa: fft",
//				"fft: ccc",
//				"bbb: tty",
//				"tty: ccc",
//				"ccc: ddd eee",
//				"ddd: hub",
//				"hub: fff",
//				"eee: dac",
//				"dac: fff",
//				"fff: ggg hhh",
//				"ggg: out",
//				"hhh: out",

//				"svr: fft byp out",
//				"fft: dac out",
//				"byp: out",
//				"dac: out",
	});

	public static final String INPUT_FILE = "C:/test/AoCPuzzle11Input.txt";

	public static void main(String argv[]) throws IOException {
		List<String> input = TEST_DATA_PART_TWO;
		if (argv.length > 0) {
			String inputFile = argv[0];
			input = Files.readAllLines(Path.of(inputFile));
		} else if (new File(INPUT_FILE).exists() && input.size() == 0) {
			String inputFile = INPUT_FILE;
			input = Files.readAllLines(Path.of(inputFile));
		}
		process(input);
	}

	private static void process(List<String> input) {
		Graph<Device, Edge<Device>> g = readGraphFromInput(input);
//		findAllPathsFromYouToOut(g);
		findAllPathsFromSvrToOutPassingThroughFFTandDAC(g);
	}

	private static void findAllPathsFromSvrToOutPassingThroughFFTandDAC(Graph<Device, Edge<Device>> g) {
		Device svr = new Device("svr");
		Device out = new Device("out");
		Device fft = new Device("fft");
		Device dac = new Device("dac");
		
		System.out.printf("Total nodes: %d%n", g.getNodeSize());
		AdjacencySystem<Device> as = AdjacencySystem.of(g);
		long svrToOutCount = as.getPathCountFromNodeToNode(svr, out);
		long fftToOutCount = as.getPathCountFromNodeToNode(fft, out);

		
		
		long svrToFft = as.getPathCountFromNodeToNode(svr, fft);
		long fftToDac = as.getPathCountFromNodeToNode(fft, dac);
		long dacToOut = as.getPathCountFromNodeToNode(dac, out);
		
		long total = svrToFft*fftToDac*dacToOut;
		System.out.println("Mybe this: "+ total);
		
//		
//		
//		
//		
//		Graph<Device, Edge<Device>> sansFft = new Graph<>(g);
//		sansFft.removeNode(fft);
//		AdjacencySystem<Device> sansFftAs = AdjacencySystem.of(sansFft);
//		long svtToOutCountNotUsingFft = sansFftAs.getPathCountFromNodeToNode(svr, out);
//				
//		Graph<Device, Edge<Device>> sansDac = new Graph<>(g);
//		sansDac.removeNode(dac);
//		AdjacencySystem<Device> sansDacAs = AdjacencySystem.of(sansDac);
//		long fftToOutNotUsingDac = sansDacAs.getPathCountFromNodeToNode(fft, out);
//
//		
//		System.out.printf("Paths from svr to out: %d%n", svrToOutCount);		
//		System.out.printf("Paths from svr to out bypassing fft: %d%n", svtToOutCountNotUsingFft);
//		long svrToOutCountUsingFft = svrToOutCount-svtToOutCountNotUsingFft;		
//		System.out.printf("Paths from svr to out using fft: %d%n", svrToOutCountUsingFft);
//		
//		System.out.printf("Paths from fft to out: %d%n", fftToOutCount);
//		System.out.printf("Paths from fft to out not using dac: %d%n", fftToOutNotUsingDac);
//		long svrToOutUsingFftAndDac = svrToOutCountUsingFft-fftToOutNotUsingDac;
//		
//		System.out.printf("Tryu this: %d%n", svrToOutUsingFftAndDac);		
		
//		List<List<Device>> serverToFFT = GraphUtil.findAllPaths(g, start, fft);
//		List<List<Device>> serverToDAC = GraphUtil.findAllPaths(g, start, dac);
//		List<List<Device>> fftToDac = GraphUtil.findAllPaths(g, svr,  fft);
//		List<List<Device>> dacToFFT = GraphUtil.findAllPaths(g,  dac,  fft);
//		List<List<Device>> fftToOut = GraphUtil.findAllPaths(g, fft,  end);
//		List<List<Device>> dacToOut = GraphUtil.findAllPaths(g, dac,  end);

		
	//	List<List<Device>> paths = GraphUtil.findAllPaths(g, start, end);
//		int serverToFFTToDacToOut = serverToFFT.size() * fftToDac.size() * dacToOut.size();
//		int serverToDacToFFTToOut = serverToDAC.size() * dacToFFT.size() * fftToOut.size();
//		System.out.printf("Total paths: %d%n", serverToFFTToDacToOut+serverToDacToFFTToOut);
//		int pathCount = fftToDac.size();
//		for(List<Device> path : paths){
//			if(path.contains(fft) && path.contains(dac)) {
//				++pathCount;
//			}
//		}
//		System.out.printf("Total paths: %d%n", pathCount);
		
	}

	private static void printPaths(List<List<Device>> paths) {
		for(List<Device> path : paths) {
			System.out.println(String.join("->", path.stream().map(d->d.name).collect(Collectors.toList())));
		}
	}

	private static void findAllPathsFromYouToOut(Graph<Device, Edge<Device>> g) {
		Device start = new Device("you");
		Device end = new Device("out");
		
		AdjacencySystem<Device> as = AdjacencySystem.of(g);
		long pathCount = as.getPathCountFromNodeToNode(start, end);

//		List<List<Device>> paths = GraphUtil.findAllPaths(g, start, end);
//		int pathCount = paths.size();
		System.out.printf("Total paths: %d%n", pathCount);
//		for(List<Device> path : paths) {
//			System.out.printf("Path: %s%n", String.join("->", path.stream().map(d->d.name).collect(Collectors.toList())));
//		}
	}

	private static Graph<Device, Edge<Device>> readGraphFromInput(List<String> input) {
		Graph<Device, Edge<Device>> g = new Graph<>();
		Map<String, List<String>> devices = new HashMap<>();
		for (String deviceData : input) {
			String[] deviceInput = deviceData.split(":");
			String deviceName = deviceInput[0];
			List<String> target = Arrays.asList(deviceInput[1].split(" "));
			devices.put(deviceName, target);
		}
		for (String deviceName : devices.keySet()) {
			if(deviceName.strip().length() > 0) {
			g.addNode(new Device(deviceName));
			}
		}
		for (Map.Entry<String, List<String>> entry : devices.entrySet()) {
			Device sourceNode = new Device(entry.getKey());
			for (String targetName : entry.getValue()) {
				if(targetName.strip().length() > 0) {
				Device targetDevice = new Device(targetName);
				if (!g.getNodes().contains(targetDevice)) {
					g.addNode(targetDevice);
				}
				g.addEdge(sourceNode, targetDevice);
				}
			}
		}
		return g;
	}

	private static class Device implements Node<Device> {

		private String name;

		private Device(String deviceName) {
			this.name = deviceName;
		}
		
		public String toString() {
			return name;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((this.name == null) ? 0 : this.name.hashCode());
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
			Device other = (Device) obj;
			if (this.name == null) {
				if (other.name != null)
					return false;
			} else if (!this.name.equals(other.name))
				return false;
			return true;
		}

	}

}
