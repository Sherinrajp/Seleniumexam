package test_package;

import org.testng.annotations.Test;

import base_package.Base_cls;

public class Registration_test extends Base_cls{

	@Test
	public void registmthd() {
		regobj.titleverify();
		regobj.detailsfill();
	}
}
