interface SectionPlaceholderProps {
  title: string;
  description: string;
}

export function SectionPlaceholder({
  title,
  description,
}: SectionPlaceholderProps) {
  return (
    <section className="flex min-h-[58vh] flex-col items-center justify-center px-6 py-12 text-center">
      <span
        className="text-4xl leading-none text-[#C5A66A]"
        aria-hidden="true"
      >
        ✦
      </span>
      <h1 className="mt-3 text-2xl font-bold text-[#1C2A40] dark:text-[#EAF0FA]">
        {title}
      </h1>
      <p className="mt-1.5 max-w-md text-sm text-[#1C2A40]/70 dark:text-[#EAF0FA]/70 sm:text-base">
        {description}
      </p>
      <p className="mt-2.5 text-xs text-[#1C2A40]/55 dark:text-[#EAF0FA]/55">
        Fondasi modul — pengembangan berikutnya
      </p>
    </section>
  );
}
