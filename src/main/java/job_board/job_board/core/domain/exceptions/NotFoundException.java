package job_board.job_board.core.domain.exceptions;

public class NotFoundException extends RuntimeException{

    public NotFoundException(String entity){
        super(
                String.format("%s pas trouvé", entity)
        );
    }
    public NotFoundException(String entity, String key){
        super(
           String.format("%s avec la clé %s pas trouvé", entity, key)
        );
    }
}
