document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('input.qty-input').forEach(inp => {
    inp.addEventListener('change', () => {
      const n = parseInt(inp.value, 10);
      if (isNaN(n) || n < 1) inp.value = 1;
    });
  });
});


