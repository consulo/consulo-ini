package consulo.ini.navigation.gotoSymbol;

import consulo.annotation.component.ExtensionImpl;
import consulo.content.scope.SearchScope;
import consulo.ide.navigation.GotoSymbolContributor;
import consulo.language.psi.scope.GlobalSearchScope;
import consulo.language.psi.search.FindSymbolParameters;
import consulo.language.psi.stub.IdFilter;
import consulo.language.psi.stub.StubIndex;
import consulo.navigation.NavigationItem;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import org.gark87.intellij.lang.ini.psi.IniProperty;
import org.gark87.intellij.lang.ini.psi.stub.IniIndexKeys;

import java.util.function.Predicate;

/**
 * @author VISTALL
 * @since 2014-04-29
 */
@ExtensionImpl
public class IniGotoSymbolContributor implements GotoSymbolContributor {
    @Override
    public void processNames(@Nonnull Predicate<String> processor, @Nonnull SearchScope scope, @Nullable IdFilter filter) {
        StubIndex.getInstance().processAllKeys(IniIndexKeys.PROPERTY_KEY, processor, (GlobalSearchScope) scope, filter);
    }

    @Override
    public void processElementsWithName(
        @Nonnull String name,
        @Nonnull Predicate<NavigationItem> processor,
        @Nonnull FindSymbolParameters parameters
    ) {
        StubIndex.getInstance().processElements(
            IniIndexKeys.PROPERTY_KEY,
            name,
            parameters.getProject(),
            parameters.getSearchScope(),
            parameters.getIdFilter(),
            IniProperty.class,
            processor
        );
    }
}
