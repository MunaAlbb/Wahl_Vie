package fileCreatorsALzao;

public class ConcreteCSVCreator extends ReaderCreatorAlzao {

	@Override
	public ReaderProductAlzao factoryMethod() throws Exception {
		// TODO Auto-generated method stub
		return new ConcreteCSVProduct();
	}
	
	

}
