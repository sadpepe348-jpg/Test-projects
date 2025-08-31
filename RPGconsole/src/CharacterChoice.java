import Creatures.CharacterType;

import static Creatures.CharacterType.*;

public class CharacterChoice {
    private CharacterType character;
    public CharacterType GetType()
    {
        return character;
    }
    public CharacterType GetCharacter(CharacterType character)
    {
         switch(character){
             case KNIGHT:
                 return this.character = KNIGHT;
             case MAGICAIN:
                 return this.character = MAGICAIN;
             case SNEAKY:
                 return this.character = SNEAKY;
             default:
                 return character = null;
         }  
    }
}
