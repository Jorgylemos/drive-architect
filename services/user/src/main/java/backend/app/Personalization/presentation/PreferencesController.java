package backend.app.Personalization.presentation;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping(path = "/users/me/preferences")
@RestController
@RequiredArgsConstructor
public class PreferencesController {

	@GetMapping
	public String getMethodName(@RequestParam String param) {
		return new String();
	}

	@PostMapping
	public String postMethodName(@RequestBody String entity) {
		return entity;
	}

}
