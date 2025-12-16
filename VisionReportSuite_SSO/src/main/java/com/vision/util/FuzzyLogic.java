package com.vision.util;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.text.similarity.LevenshteinDistance;

import com.sun.xml.bind.v2.runtime.unmarshaller.XsiNilLoader.Array;

import edu.emory.mathcs.backport.java.util.Arrays;

public class FuzzyLogic {

	public static void main(String[] args) {
		try {
			String searchString = "Deepak";
			String[] list = { "Deepak", "SDeepak", "Deepak kumaran", "abc pavithra", "Sunoida", "peter", "John" };
			ArrayList<String> strlst = new ArrayList<>();
			strlst.add("Deepak");
			strlst.add("Deepaks");
			strlst.add("Deepak121212");
			strlst.add("Deepa23423232k");
			strlst.add("D23232323232eepak");
			List<String> matches = strlst.stream()
					.filter(n -> ((findMatch(searchString,n)) != 0))
					.collect(Collectors.toList());
			//matches.forEach(n -> //System.out.println(n));
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	private static double findMatch(String searchStr, String str) {
		LevenshteinDistance distance = new LevenshteinDistance();
		Double percentage = 0.00;
		int editDistance = distance.apply(searchStr, str);
		int maxLength = Math.max(searchStr.length(), str.length());
		double matchPercentage = (1 - (double) editDistance / maxLength) * 100;
		//System.out.println("Search String["+str+"] ["+matchPercentage+"]");
		return percentage;
	}
}
