/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponenta;

import java.io.Serializable;

/**
 *
 * @author pc
 */
public class JMBG implements Serializable{
    
   // private static final long serialVersionUID=1l;
    
    private String jmbg="";
    private String pol="";
    private String drzavaRodjenja="";
    private String mestoRodjenja="";
    

    public String getJmbg() {
        return jmbg;
    }

    public void setJmbg(String jmbg) {
        if(!isValid(jmbg)){
            throw new IllegalArgumentException("Neispravan JMBG");
        }
        this.jmbg=jmbg;
        this.pol=Pol(jmbg);
        RegionRodjenja(jmbg);
    }
    
    
    
    private boolean isValid(String jmbg){
  
		if (jmbg == null) {
			return false;
		} else if (jmbg.equals("")) {
			return false;
		} else if (jmbg.length() != 13) {
			return false;
		}

			Integer A = Integer.parseInt(jmbg.substring(0, jmbg.length() - 12));
			Integer B = Integer.parseInt(jmbg.substring(1, jmbg.length() - 11));
			Integer C = Integer.parseInt(jmbg.substring(2, jmbg.length() - 10));
			Integer D = Integer.parseInt(jmbg.substring(3, jmbg.length() - 9));
			Integer E = Integer.parseInt(jmbg.substring(4, jmbg.length() - 8));
			Integer F = Integer.parseInt(jmbg.substring(5, jmbg.length() - 7));
			Integer G = Integer.parseInt(jmbg.substring(6, jmbg.length() - 6));
			Integer H = Integer.parseInt(jmbg.substring(7, jmbg.length() - 5));
			Integer I = Integer.parseInt(jmbg.substring(8, jmbg.length() - 4));
			Integer J = Integer.parseInt(jmbg.substring(9, jmbg.length() - 3));
			Integer K = Integer.parseInt(jmbg.substring(10, jmbg.length() - 2));
			Integer L = Integer.parseInt(jmbg.substring(11, jmbg.length() - 1));
			Integer M = Integer.parseInt(jmbg.substring(12, jmbg.length() - 0));

			int kontrolnacifra = 11 - ((7 * (A + G) + 6 * (B + H) + 5 * (C + I)
					+ 4 * (D + J) + 3 * (E + K) + 2 * (F + L)) % 11);

			Integer danRodjenjaINT = Integer.parseInt(jmbg.substring(0,
					jmbg.length() - 11));
			Integer mesecRodjenjaINT = Integer.parseInt(jmbg.substring(2,
					jmbg.length() - 9));
			Integer godinaRodjenjaINT = Integer.parseInt(jmbg.substring(4,
					jmbg.length() - 6));

			if (mesecRodjenjaINT > 12) {
				return false;
			}

			else if (mesecRodjenjaINT == 1) {
				if (danRodjenjaINT > 31) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 2) {
				if (godinaRodjenjaINT % 4 == 0) {

					if (danRodjenjaINT > 29) {
						return false;
					}

				} else if (godinaRodjenjaINT % 4 != 0) {

					if (danRodjenjaINT > 28) {
						return false;
					}
				}
			}

			else if (mesecRodjenjaINT == 3) {
				if (danRodjenjaINT > 31) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 4) {
				if (danRodjenjaINT > 30) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 5) {
				if (danRodjenjaINT > 31) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 6) {
				if (danRodjenjaINT > 30) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 7) {
				if (danRodjenjaINT > 31) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 8) {
				if (danRodjenjaINT > 31) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 9) {
				if (danRodjenjaINT > 30) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 10) {
				if (danRodjenjaINT > 31) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 11) {
				if (danRodjenjaINT > 30) {
					return false;
				}
			}

			else if (mesecRodjenjaINT == 12) {
				if (danRodjenjaINT > 31) {
					return false;
				}
			}

			else {

				int brojac = 0;
				for (int i = 0; i < jmbg.length(); i++) {
					if (Character.isDigit(jmbg.charAt(i))) {

						brojac++;

					} else {
						return false;
					}

				}


				if (brojac == 13) {
                                        System.out.println("Sve je u redu");
				}
			}


			if (kontrolnacifra <= 9) {
				if (kontrolnacifra != M) {
					return false;
				} else {

				}
			} else if (kontrolnacifra > 9) {
				if (M != 0) {
					return false;
				} else {

				}
			}

	
       return true;
       
   }
    
    private String Pol(String jmbg) {

        Integer pol = Integer.parseInt(jmbg.substring(9, jmbg.length() - 1));

        if (pol < 500) {
                return "Muški";
                //this.pol = "Muški";
        } else if (pol >= 500) {
                return "Ženski";
                //this.pol = "Ženski";
        }
	return "Nije definisano";	
    }
    
    
    private void RegionRodjenja(String jmbg) {


        Integer regionRodjenja = Integer.parseInt(jmbg.substring(7,jmbg.length() - 4));
        
        // Rodjeni u Bosna i Hercegovina

        if (regionRodjenja >= 10 && regionRodjenja <= 19) {
                this.drzavaRodjenja = "Bosna i Hercegovina";

                switch (regionRodjenja) {

                case 10:
                        this.mestoRodjenja = "Banja Luka";
                        break;

                case 11:
                        this.mestoRodjenja = "Bihać";
                        break;

                case 12:
                        this.mestoRodjenja = "Doboj";
                        break;

                case 13:
                        this.mestoRodjenja = "Goražde";
                        break;

                case 14:
                        this.mestoRodjenja = "Livno";
                        break;

                case 15:
                        this.mestoRodjenja = "Mostar";
                        break;

                case 16:
                        this.mestoRodjenja = "Prijedoro";
                        break;

                case 17:
                        this.mestoRodjenja = "Sarajevo";
                        break;

                case 18:
                        this.mestoRodjenja = "Tuzla";
                        break;

                case 19:
                        this.mestoRodjenja = "Zenica";
                        break;

                default:
                        this.mestoRodjenja = "Nije Poznato";
                        break;

                }

        }

	// Rodjeni u Crna Gora

        else if (regionRodjenja > 20 && regionRodjenja < 30) {
                this.drzavaRodjenja = "Republika Crna Gora";

                switch (regionRodjenja) {

                case 21:
                        this.mestoRodjenja = "Podgorica";
                        break;

                case 22:
                        this.mestoRodjenja = "Bar, Ulcinj";
                        break;

                case 23:
                        this.mestoRodjenja = "Budva, Kotor, Tivat";
                        break;

                case 24:
                        this.mestoRodjenja = "Herceg Novi";
                        break;

                case 25:
                        this.mestoRodjenja = "Cetinje";
                        break;

                case 26:
                        this.mestoRodjenja = "Nikšić";
                        break;

                case 27:
                        this.mestoRodjenja = "Barane, Rožaje, Plav, Andrijevica";
                        break;

                case 28:
                        this.mestoRodjenja = "Bijelo Polje, Mojkovac";
                        break;

                case 29:
                        this.mestoRodjenja = "Pljevlja, Žabljak";
                        break;

                default:
                        this.mestoRodjenja = "Nije Poznato";
                        break;

                }

        }

    // Rodjeni u Hrvatskoj

        else if (regionRodjenja >= 30 && regionRodjenja < 40) {
                this.drzavaRodjenja = "Republika Hrvatska";

                switch (regionRodjenja) {

                case 30:
                        this.mestoRodjenja = "Osjek";
                        break;

                case 31:
                        this.mestoRodjenja = "Podravina";
                        break;

                case 32:
                        this.mestoRodjenja = "Medjimurje";
                        break;

                case 33:
                        this.mestoRodjenja = "Zagreb";
                        break;

                case 34:
                        this.mestoRodjenja = "Karlovac";
                        break;

                case 35:
                        this.mestoRodjenja = "Lika";
                        break;

                case 36:
                        this.mestoRodjenja = "Rijeka, Iskra";
                        break;

                case 37:
                        this.mestoRodjenja = "Karlovac";
                        break;

                case 38:
                        this.mestoRodjenja = "Dalmacija";
                        break;

                default:
                        this.mestoRodjenja = "Nije Poznato";
                        break;

                }

        }

    // Rodjeni u Makedoniji

        else if (regionRodjenja > 40 && regionRodjenja < 50) {
                this.drzavaRodjenja = "Republika Severna Makedonija";

                switch (regionRodjenja) {

                case 41:
                        this.mestoRodjenja = "Bitola";
                        break;

                case 42:
                        this.mestoRodjenja = "Kumanovo";
                        break;

                case 43:
                        this.mestoRodjenja = "Ohrid";
                        break;

                case 44:
                        this.mestoRodjenja = "Prilep";
                        break;

                case 45:
                        this.mestoRodjenja = "Skoplje";
                        break;

                case 46:
                        this.mestoRodjenja = "Strumica";
                        break;

                case 47:
                        this.mestoRodjenja = "Tetovo";
                        break;

                case 48:
                        this.mestoRodjenja = "Veles";
                        break;

                case 49:
                        this.mestoRodjenja = "Stip";
                        break;

                default:
                        this.mestoRodjenja = "Nije Poznato";
                        break;

                }

        }

    // Rodjeni u Sloveniji

        else if (regionRodjenja >= 50 && regionRodjenja < 60) {
                this.drzavaRodjenja = "Republika Slovenija";
                this.mestoRodjenja = "Republika Slovenija";

        }

    // Rodjeni u Srbiji


    else if (regionRodjenja > 70 && regionRodjenja < 80) {
            this.drzavaRodjenja = "Republika Srbija";

            switch (regionRodjenja) {

            case 71:
                    this.mestoRodjenja = "Beograd";
                    break;

            case 72:
                    this.mestoRodjenja = "Kragujevac, Jagodina";
                    break;

            case 73:
                    this.mestoRodjenja = "Niš, Pirot, Toplica";
                    break;

            case 74:
                    this.mestoRodjenja = "Leskovac, Vranje";
                    break;

            case 75:
                    this.mestoRodjenja = "Bor, Zaječar";
                    break;

            case 76:
                    this.mestoRodjenja = "Smederevo, Požarevac";
                    break;

            case 77:
                    this.mestoRodjenja = "Mačva, Kolubara";
                    break;

            case 78:
                    this.mestoRodjenja = "Kraljevo, Kruševac";
                    break;

            case 79:
                    this.mestoRodjenja = "Užice";
                    break;

            default:
                    this.mestoRodjenja = "Nije Poznato";
                    break;

            }

    }


        else if (regionRodjenja >= 80 && regionRodjenja < 90) {
                this.drzavaRodjenja = "Republika Srbija";

                switch (regionRodjenja) {

                case 80:
                        this.mestoRodjenja = "Novi Sad";
                        break;

                case 81:
                        this.mestoRodjenja = "Sombor";
                        break;

                case 82:
                        this.mestoRodjenja = "Subotica";
                        break;

                case 83:
                        this.mestoRodjenja = "Vrbas";
                        break;

                case 84:
                        this.mestoRodjenja = "Kikinda";
                        break;

                case 85:
                        this.mestoRodjenja = "Zrenjanin";
                        break;

                case 86:
                        this.mestoRodjenja = "Pančevo";
                        break;

                case 87:
                        this.mestoRodjenja = "Vršac";
                        break;

                case 88:
                        this.mestoRodjenja = "Ruma";
                        break;

                case 89:
                        this.mestoRodjenja = "Sremska Mitrovica";
                        break;

                default:
                        this.mestoRodjenja = "Nije Poznato";
                        break;

                }

        }


        else if (regionRodjenja > 90 && regionRodjenja < 99) {
                this.drzavaRodjenja = "Republika Srbija";

                switch (regionRodjenja) {

                case 81:
                        this.mestoRodjenja = "Priština";
                        break;

                case 92:
                        this.mestoRodjenja = "Kosovksa Mitrovica";
                        break;

                case 93:
                        this.mestoRodjenja = "Peć";
                        break;

                case 94:
                        this.mestoRodjenja = "Đakovica";
                        break;

                case 95:
                        this.mestoRodjenja = "Prizren";
                        break;

                case 96:
                        this.mestoRodjenja = "Gnjilane";
                        break;

                default:
                        this.mestoRodjenja = "Nije Poznato";
                        break;

                }

        }

        else {
                this.drzavaRodjenja = " Nije poznato";
                this.mestoRodjenja = " Nije poznato";
        }
    
    }

    public String getPol() {
        return pol;
    }

    public void setPol(String pol) {
        this.pol = pol;
    }

    public String getDrzavaRodjenja() {
        return drzavaRodjenja;
    }

    public void setDrzavaRodjenja(String drzavaRodjenja) {
        this.drzavaRodjenja = drzavaRodjenja;
    }

    public String getMestoRodjenja() {
        return mestoRodjenja;
    }

    public void setMestoRodjenja(String mestoRodjenja) {
        this.mestoRodjenja = mestoRodjenja;
    }
    
    
    

}
