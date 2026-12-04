package com.Collections;

import java.util.HashSet;
import java.util.Set;

public class TestHashSet {

	public static void main(String[] args) {
		Set<Integer> s = new HashSet<>();
		s.add(18);//18
		s.add(45);//13
		s.add(7);//7
		s.add(99);//3
		s.add(25);//25
		s.add(63);//31
		s.add(12);//12
		s.add(88);//24
		s.add(34);//2
		s.add(56);//24
		s.add(72);//8
		s.add(10);//10
		s.add(41);//9
		s.add(5);//5
		s.add(30);//30
		System.out.println(s);// 34 99 5 7 72 41 10 12 45 18 88 56 25 30 63
	}

}
