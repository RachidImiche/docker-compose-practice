package ma.ensa.tpdevops;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {


    @Autowired
    private ItemRepository repo;

    @PostMapping("/addEntity")
    public Item addEntity(@RequestBody Item item) {
        return repo.save(item);
    }

    @GetMapping("/getEntity")
    public List<Item> getEntity() {
        return repo.findAll();
    }



}
