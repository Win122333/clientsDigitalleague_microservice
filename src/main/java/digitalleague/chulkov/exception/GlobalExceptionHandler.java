package digitalleague.chulkov.exception;

import digitalleague.chulkov.dto.ErrorResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        log.warn("Неправильно введеные данные: {}", e.getMessage());
        ErrorResponseDto response = new ErrorResponseDto()
                .status(e.getStatusCode().value())
                .error(e.getFieldErrors().stream()
                        .map(DefaultMessageSourceResolvable::getDefaultMessage)
                        .reduce("", (x, z) -> x.concat(" ").concat(z)))
                .message("Ошибка валидации");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleClientNotFoundException(ClientNotFoundException e) {
        log.warn("Клиент не найден: {}", e.getMessage());
        ErrorResponseDto errorResponseDto = new ErrorResponseDto()
                .error("Клиента с данным id не существует")
                .status(HttpStatus.NOT_FOUND.value())
                .message(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
}
