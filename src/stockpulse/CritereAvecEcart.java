package stockpulse;

public class CritereAvecEcart
implements CritereInventaire<LigneInventaire> {

@Override
public boolean tester(LigneInventaire ligne) {
return ligne.getEcart() != 0;
}
}