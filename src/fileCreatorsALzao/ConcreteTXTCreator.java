package fileCreatorsALzao;

public class ConcreteTXTCreator extends ReaderCreatorAlzao {

	@Override
	public ReaderProductAlzao factoryMethod() throws Exception {
		// TODO Auto-generated method stub
		return new ConcreteTXTProduct();
	}

}
