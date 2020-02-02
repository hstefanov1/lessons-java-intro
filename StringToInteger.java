private static int toInteger(String s) {
	int ret = 0;
	try {
		ret = Integer.parseInt(s);
	} catch (Exception e) {
		e.printStackTrace();
	}
	return ret;
}