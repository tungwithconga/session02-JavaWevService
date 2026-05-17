package ra.session02.payload;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiDataResponse<T> {
    private int status;
    private String message;
    private T data;
}
