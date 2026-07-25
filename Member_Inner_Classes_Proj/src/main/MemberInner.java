package main;

import test.InstanceInner;
import test.LocalInner;
import test.StaticInner;

public class MemberInner {

	public static void main(String[] args) 
	{
		StaticInner si = new StaticInner();
		si.mk(); 
		System.out.println("****Static Member Inner Classes****");
        StaticInner.StaticInner2 sti = new StaticInner.StaticInner2();
        StaticInner.StaticInner2.mk();
        sti.mk(111);
        InstanceInner ii1 = new InstanceInner();
        ii1.kmk();
        System.out.println("****Instance Member InnerClasses****");
        InstanceInner.InstanceInner2 ii = ii1.new InstanceInner2();
        InstanceInner.InstanceInner2.kmk();
        ii.kmk(555);
        System.out.println("****LocalInnerClass****");
        LocalInner li = new LocalInner();
        li.aaa();
	}
}